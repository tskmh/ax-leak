# Déobfuscation d'ArceusUI.lua (Luraph v13.6.7)

## Résultat

- `ArceusUI-strings-dechiffrees.txt` — **pool de constantes déchiffrées** : 11 245 strings brutes → 1 424 uniques → **353 lisibles**, extraites pendant la désérialisation du payload VM (0,9 s d'exécution).

## Ce qu'on y trouve

| Catégorie | Strings |
|---|---|
| Identité | `Arceus X`, `Logo.png`, `Logo2.png`, `config`, `security` |
| API publique | `AddButton`, `AddToggle`, `writedialog`, `printuiconsole`, `printuierror`, `printuiwarn`, `printoutput` |
| Rendu Roblox | `TweenService`, `TweenPosition`, `TweenSizeAndPosition`, `TweenInfo`, `Quad`, `CornerRadius`, `ZIndexBehavior`, `ClipsDescendants`, `ImageTransparency`, `EasingDirection`, `ColorSequenceKeypoint`, `GuiObject`, `ImageButton`, `TextLabel`, `Draggable`, `WaitForChild`, `GetService`, `RunService` |
| Détection d'executeur | `identifyexecutor`, `Synapse X v2`, `Synapse X v3`, `Krnl`, `CfxLua 5.3`, `LuaGLM 5.4`, `issecure` |
| Capacités testées | `clonefunction`, `restorefunction`, `getcustomasset`, `getrawmetatable`, `setrawmetatable`, `isfunctionhooked`, `writefile`, `appendfile`, `getgenv`, `getrenv`, `getsenv` |
| Console | `rconsoleinfo`, `rconsolewarn`, `rconsoleerr`, `rconsoleprint`, `consoleprint`, `consolewarn`, `consoleerr`, `printconsole` |
| Infra Luraph | templates d'erreur `Luraph Script:`, `attempt to yield across metamethod/C%-call boundary`, `scrub`, `LPH_NO_UPVALUES` |

## Méthode (reproductible)

1. Le fichier = wrapper Luraph : machine à états flottante + payload hexadécimal `LPH+D56D3400...` (110 Ko décodés).
2. Compiler LuaJIT 2.1 avec un dump au niveau C dans `lj_str_new` (`src/lj_str.c`) : chaque string internée est écrite (longueur + octets) dans un fichier si `AX_STRDUMP` est défini.
3. Exécuter le script sous ce LuaJIT. Le VM déchiffre ses constantes au chargement → toutes passent par l'internage → capturées.
4. Dédupliquer et filtrer les préfixes (les strings construites par concaténation produisent tous leurs préfixes intermédiaires).

Pourquoi le niveau C : le VM vérifie `iscclosure` sur les fonctions de `string` — un hook Lua (closure) déclenche l'anti-tamper et l'exécution boucle. Un hook dans `lj_str_new` est invisible depuis Lua.

## Limites

- L'exécution s'arrête sur une erreur `io` volontaire : le VM scrubbe `io` de l'environnement du chunk et le payload y accède ensuite (anti-tamper, cf. `securitycheck` dans le repo SPDM). Le bypass `rawset` côté C ne suffit pas — le scrubber utilise une affectation normale `t[k]=nil`.
- Récupérer les **corps de fonctions** (sémantique) exigerait de mapper les opcodes randomisés du VM — hors scope, cf. la note du proto dump : Luraph randomise les opcodes à chaque build.
- Ce pool correspond à la **librairie UI v3 côté script**. Le menu in-game de la version APK (NEO) est dessiné séparément en natif (Dear ImGui, voir native/REPORT.md).
