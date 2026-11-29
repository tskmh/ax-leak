# ax-leak

Analyse statique / « source » décompilé de **Roblox Arceus X v5.2.4.4** (APK `Roblox.Arceus.X.v5.2.4.4.apk`, release 2.4.4 de [SPDMTiahh/Updates](https://github.com/SPDMTiahh/Updates)).

> ⚠️ À but éducatif / recherche uniquement. Le code contenu ici est décompilé (jadx 1.5.7) depuis un APK tiers ; tout le code original appartient à ses auteurs respectifs (Roblox Corporation, SPDM Team).

## Ce que c'est

**Pas** une app standalone : c'est le **client Roblox Android officiel** (`com.roblox.client` v2.748.1527) **repackagé** avec un executor Lua greffé dessus.

## Architecture

| Couche | Où | Rôle |
|---|---|---|
| Point d'entrée patché | `ActivitySplash.onCreate` / `MainGameActivity.onCreate` | appel injecté → `com.axjava.Main.Start(Context)` |
| Couche Java du mod | `classes4.dex` → `com.axjava` | pont JNI, overlay, WebView, auto-update |
| Payload natif déguisé | `libzstd-jni-1.5.7-6.so` (14 Mo) | vrai zstd en façade + module Arceus (ImGui, VM Luau, hooks) |
| Client hôte | `libroblox.so` (104 Mo) | intact, aucune trace Arceus |

## Flux de démarrage

```
ActivitySplash.onCreate
  → com.axjava.Main.Start(context)           // patch injecté
    → System.loadLibrary("zstd-jni-1.5.7-6") // payload déguisé
    → lIIlIIlIIlII(activity)                 // entry native obfusquée
      → hooks in-process du VM Luau de libroblox + overlay ImGui
    → CrashHandler.init()
    → b(context)                             // demande WRITE_EXTERNAL_STORAGE / MANAGE_EXTERNAL_STORAGE
```

## Composants Java (`com.axjava`)

- **`Main`** — bootstrap : charge la lib native, entry `lIIlIIlIIlII(Activity)` (nom obfusqué), demande les permissions stockage.
- **`JNIFunctions`** — pont JNI complet : API fichiers (dossier `ArceusFolder`, **autoexec**), `Http_request` (alimente `game:HttpGet`), presse-papiers (+ historique), batterie/WiFi/densité/refresh rate, vibration, `AX_UpdatePopupAndMaybeInstall` (auto-update = télécharge un APK, d'où `REQUEST_INSTALL_PACKAGES`).
- **`AXWebViewController`** — WebView contrôlée, `evalJs` + bridge JS→natif (`nativeOnJsMessage`), user-agent aléatoire. Utilisée pour script hub / key system via `spdmteam.com`.
- **`OverlayInputWindow`** — fenêtre flottante : capte touchs/clavier et les transmet au jeu (`SendParamsToArceusTouch`, `SendParamsToArceus`).
- **`MainActivity`** — helper pour retrouver la MainActivity de Roblox.
- **`CrashHandler`** — intercepte les uncaught exceptions pour que le mod ne crash pas l'hôte.

Voir [java/com/axjava/](java/com/axjava/) (décompilation Java) et [smali/com/axjava/](smali/com/axjava/) (désassembly).

## Payload natif

`libzstd-jni-1.5.7-6.so` exporte les vrais symboles `Java_com_github_luben_zstd_*` (couverture) mais contient le module Arceus complet :

- **Dear ImGui 1.92.5** (backends OpenGL3 + Vulkan) → menu flottant dessiné par-dessus le jeu
- **Compilateur/VM Luau complet** embarqué (opcodes Luau, codegen, dominator tree)
- **Hooks du VM Luau de Roblox** (résolus à l'exécution, in-process) :
  - `getScriptBytecode` — lit/renvoie du bytecode custom au VM Roblox
  - `ExecuteScript`, `AddCoreScriptLocal`, `CoreScriptSyncService`
  - détournement du système **LuaUrl** de Roblox : `RegisterLuaUrl`, `StartLuaUrlDelivery`, `OnLuaUrl`, `GetLastLuaUrl`
- **IPC par fichiers** : overlay ↔ moteur via `/data/data/com.roblox.client/files/ac_%04u_acpkt.bin`
- Divers : `sendRobloxEvent`, `SetRobloxLocaleId`, `PromptRobloxPurchase`, `IgnoreExecutor`
- Endpoint distant : `https://spdmteam.com/darkrai`

Voir [native/arceus_strings.txt](native/arceus_strings.txt) et [native/REPORT.md](native/REPORT.md).

## Injection des scripts (résumé)

```
script utilisateur (overlay ImGui)
  → compilé en bytecode Luau par le compilateur embarqué
  → injecté dans le VM Luau de Roblox via getScriptBytecode / canal LuaUrl
  → exécuté dans le jeu, avec l'API du mod (Http_request, fichiers, events…)
```

## Permissions ajoutées vs client officiel

- `REQUEST_INSTALL_PACKAGES` — auto-update installe des APK
- `MANAGE_EXTERNAL_STORAGE` — accès total au stockage

## Reproduction de l'analyse

```bash
jadx --no-res -d out classes4.dex          # java com/axjava
jadx --single-class com.roblox.client.startup.ActivitySplash \
     --decompilation-mode fallback --no-res -d splash classes2.dex
strings -n 6 lib/arm64-v8a/libzstd-jni-1.5.7-6.so
```
