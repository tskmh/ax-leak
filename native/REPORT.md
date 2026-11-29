# Payload natif — `libzstd-jni-1.5.7-6.so`

SHA256 et extraction : voir `arceus_strings.txt`.

## Preuve du déguisement

- Exporte les vrais symboles JNI zstd : `Java_com_github_luben_zstd_Zstd_*` (~40 symboles)
- Taille : 14 383 416 octets (zstd-jni réel ≈ 1,5 Mo)
- Chaînes non-zstd présentes : `Arceus`, `[AXNEXT]`, `/data/data/com.roblox.client/files/ac_%04u_acpkt.bin`, `https://spdmteam.com/darkrai`

## Contenu identifié

| Composant | Évidence |
|---|---|
| Dear ImGui 1.92.5 | `Dear ImGui 1.92.5 (19250)`, `imgui_impl_opengl3`, `imgui_impl_vulkan`, `imgui.ini` |
| Backends rendu overlay | `ImGui_ImplOpenGL3_CreateDeviceObjects`, `ImGuiBackendFlags_RendererHasTextures` |
| Compilateur/VM Luau | opcodes Luau (`RefNotNegateLength`, `ForInitGeneric`…), dominator tree, `[AXNEXT] invalid key` |
| Hooks VM Roblox | `getScriptBytecode did not return a string`, `ExecuteScript`, `AddCoreScriptLocal`, `CoreScriptSyncService` |
| Détournement LuaUrl | `RegisterLuaUrl`, `StartLuaUrlDelivery`, `StopLuaUrlDelivery`, `OnLuaUrl`, `GetLastLuaUrl` |
| IPC overlay↔moteur | `/data/data/com.roblox.client/files/ac_%04u_acpkt.bin` |
| Événements jeu | `sendRobloxEvent`, `SetRobloxLocaleId`, `PromptRobloxPurchase`, `PromptRobloxSubscriptionPurchase` |
| Endpoint distant | `https://spdmteam.com/darkrai` |
| Toolchain | clang NDK (r487747, multiple versions = libs liées statiquement), curl + OpenSSL embarqués |

## Charges Java→natif (méthodes `native` déclarées)

- `com.axjava.Main.lIIlIIlIIlII(Activity)` — entry, nom volontairement illisible
- `com.axjava.JNIFunctions.SendParamsToArceus(Z I I Z I)`, `SendParamsToArceusTouch(I F F I)`, `SendButton()`, `handleTextInput(String)`
- `com.axjava.AXWebViewController.nativeOnJsMessage/nativeOnPageStarted/nativeOnPageFinished/nativeOnRedirect/nativeOnButtonClicked`

Ces symboles JNI ne sont **pas** exportés dynamiquement → enregistrés via `RegisterNatives` au démarrage (d'où l'absence de `Java_com_axjava_*` dans les exports).

## Remarques

- Aucune trace Arceus dans `libroblox.so` : l'hôte Roblox n'est pas modifié, tous les hooks se font depuis le payload chargé dans le même processus (pas de ptrace/injection externe).
- Un client curl + OpenSSL complet est lié statiquement (réseau indépendant de l'app hôte).
