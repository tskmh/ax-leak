# ax-leak

Static analysis / decompiled "source" of **Roblox Arceus X v5.2.4.4** (APK `Roblox.Arceus.X.v5.2.4.4.apk`, release 2.4.4 of [SPDMTiahh/Updates](https://github.com/SPDMTiahh/Updates)).

> ⚠️ Educational / research purposes only. All code here was decompiled (jadx 1.5.7 + apktool 3.0.3) from a third-party APK; all original code belongs to its respective owners (Roblox Corporation, SPDM Team). If you are a rights holder and want something removed, open an issue or contact the repo owner — takedowns will be honored.

## What it is

**Not** a standalone app: it is the **official Android Roblox client** (`com.roblox.client` v2.748.1527) **repackaged** with a Lua executor grafted on top.

## Repository layout

| Path | Contents |
|---|---|
| [`source/java/`](source/java/) | Complete jadx decompile of **all 4 DEX files** — 13,669 classes (99 MB), including the full Roblox client + the `com.axjava` mod layer |
| [`source/AndroidManifest.xml`](source/AndroidManifest.xml), [`source/res/`](source/res/), [`source/assets/`](source/assets/), [`source/apktool.yml`](source/apktool.yml), [`source/unknown/`](source/unknown/) | apktool decode of the APK (resources, assets, manifest) |
| [`java/com/axjava/`](java/com/axjava/) | Curated, readable decompile of the **mod layer only** (`classes4.dex`) |
| [`smali/com/axjava/`](smali/com/axjava/) | Smali disassembly of the mod layer |
| [`smali/patches/`](smali/patches/) | The two injected entry points (`ActivitySplash.onCreate`, `MainGameActivity.onCreate`) |
| [`native/`](native/) | Native payload analysis (`libzstd-jni-1.5.7-6.so`) + curated strings |
| [`ui/`](ui/) | Arceus UI library, deobfuscation notes, official scripts, spdmteam.com snapshot |

Native libs are in [`source/lib/arm64-v8a/`](source/lib/arm64-v8a/) (126 MB), stored via **Git LFS** (clone with `git lfs pull`).

## Architecture

| Layer | Where | Role |
|---|---|---|
| Patched entry point | `ActivitySplash.onCreate` / `MainGameActivity.onCreate` | injected call → `com.axjava.Main.Start(Context)` |
| Mod Java layer | `classes4.dex` → `com.axjava` | JNI bridge, overlay, WebView, auto-update |
| Disguised native payload | `libzstd-jni-1.5.7-6.so` (14 MB) | genuine zstd as cover + Arceus module (ImGui, Luau VM, hooks) |
| Host client | `libroblox.so` (104 MB) | untouched, zero Arceus traces |

## Startup flow

```
ActivitySplash.onCreate
  → com.axjava.Main.Start(context)           // injected patch
    → System.loadLibrary("zstd-jni-1.5.7-6") // disguised payload
    → lIIlIIlIIlII(activity)                 // obfuscated native entry
      → in-process hooks of libroblox's Luau VM + ImGui overlay
    → CrashHandler.init()
    → b(context)                             // requests WRITE_EXTERNAL_STORAGE / MANAGE_EXTERNAL_STORAGE
```

## Java components (`com.axjava`)

- **`Main`** — bootstrap: loads the native lib, entry `lIIlIIlIIlII(Activity)` (obfuscated name), requests storage permissions.
- **`JNIFunctions`** — full JNI bridge: file API (`ArceusFolder`, **autoexec**), `Http_request` (backs `game:HttpGet`), clipboard (+ history), battery/WiFi/density/refresh rate, vibration, `AX_UpdatePopupAndMaybeInstall` (auto-update downloads an APK — hence `REQUEST_INSTALL_PACKAGES`).
- **`AXWebViewController`** — controlled WebView, `evalJs` + JS→native bridge (`nativeOnJsMessage`), random user-agent. Used for the script hub / key system via `spdmteam.com`.
- **`OverlayInputWindow`** — floating window: captures touches/keyboard and forwards them to the game (`SendParamsToArceusTouch`, `SendParamsToArceus`).
- **`MainActivity`** — helper to locate the Roblox MainActivity.
- **`CrashHandler`** — intercepts uncaught exceptions so the mod doesn't crash the host.

See [java/com/axjava/](java/com/axjava/) (Java decompile) and [smali/com/axjava/](smali/com/axjava/) (disassembly).

## Native payload

`libzstd-jni-1.5.7-6.so` exports genuine `Java_com_github_luben_zstd_*` symbols (cover) but contains the full Arceus module:

- **Dear ImGui 1.92.5** (OpenGL3 + Vulkan backends) → floating menu drawn over the game
- **Full embedded Luau compiler/VM** (Luau opcodes, codegen, dominator tree)
- **Hooks into Roblox's Luau VM** (resolved at runtime, in-process):
  - `getScriptBytecode` — reads/returns custom bytecode to the Roblox VM
  - `ExecuteScript`, `AddCoreScriptLocal`, `CoreScriptSyncService`
  - hijacking of Roblox's **LuaUrl** system: `RegisterLuaUrl`, `StartLuaUrlDelivery`, `OnLuaUrl`, `GetLastLuaUrl`
- **File-based IPC**: overlay ↔ engine via `/data/data/com.roblox.client/files/ac_%04u_acpkt.bin`
- Misc: `sendRobloxEvent`, `SetRobloxLocaleId`, `PromptRobloxPurchase`, `IgnoreExecutor`
- Remote endpoint: `https://spdmteam.com/darkrai`

See [native/arceus_strings.txt](native/arceus_strings.txt) and [native/REPORT.md](native/REPORT.md).

## Script injection (summary)

```
user script (ImGui overlay)
  → compiled to Luau bytecode by the embedded compiler
  → injected into Roblox's Luau VM via getScriptBytecode / LuaUrl channel
  → executed in-game, with the mod API (Http_request, files, events…)
```

## UI (`ui/`)

The in-app UI is **not stored in plaintext** in the APK (no local HTML/JS, no embedded zstd frames, ImGui labels absent from `.rodata`). What exists:

- **In-game menu**: native floating overlay (Dear ImGui 1.92.5, OpenGL3/Vulkan backends) with Player, Executor, Script Hub, Games Hub, Settings sections — drawn over the game via `CustomGLSurfaceView` + `OverlayInputWindow`
- **[ui/ArceusUI.lua](ui/ArceusUI.lua)**: official UI library (v1.0.3, by Riky47 / SPDM Team) — Luraph v13.6.7 obfuscated; it's the API scripts use to build their panels (`ArceusUI:AddButton`, `AddComboBox`…)
- **[ui/ArceusUI-strings-dechiffrees.txt](ui/ArceusUI-strings-dechiffrees.txt)**: 353 strings decrypted from its constant pool + [method write-up](ui/DEOBFUSCATION.md) (in French)
- **[ui/examples/](ui/examples/)**: official SPDM scripts using this API (Executor, Fly, Keyboard, Shiftlock, Aimbot)
- **[ui/spdm-website/](ui/spdm-website/)**: snapshot of spdmteam.com/darkrai (React SPA — key-system funnel 1→6, plans, docs) loaded in the `AXWebViewController` with the "Auto Complete Key system" button and the `AXNative.postMessage` JS bridge
- `v5.spdmteam.com` = direct APK download server (zip), not an app

Note: NEO 2.4.4 and V5 2.4.4 are **the same binary 2 bytes apart** (inverted flag at offset 0xBB5D78: `00,01` → `01,00`) — NEO is a rebrand.

## Added permissions vs official client

- `REQUEST_INSTALL_PACKAGES` — auto-update installs APKs
- `MANAGE_EXTERNAL_STORAGE` — full storage access

## Reproducing the analysis

```bash
jadx --no-res -d out classes4.dex          # java com/axjava
jadx -d full --no-res classes.dex classes2.dex classes3.dex classes4.dex   # source/java/
java -jar apktool_3.0.3.jar d -f --no-src -o apktool-decode app.apk        # source/ (res, assets, manifest)
jadx --single-class com.roblox.client.startup.ActivitySplash \
     --decompilation-mode fallback --no-res -d splash classes2.dex
strings -n 6 lib/arm64-v8a/libzstd-jni-1.5.7-6.so
```
