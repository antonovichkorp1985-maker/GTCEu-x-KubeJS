# GTCEu x KubeJS Bridge

Bridges GTCEu 7.0.2 (Minecraft 1.21.1) to KubeJS 2101.7.2+: reroutes the single KJSCallWrapper.recipeEventHasListeners() call to the relocated KubeJS class via a mixin + reflection (works with old and new KubeJS layouts). Fixes GregTech-Modern issue #4113 until an official 1.21.1 release ships it.

## Author
ChemistryCat (https://github.com/antonovichkorp1985-maker)

## License
MIT

## Repository Structure
- `LICENSE` — MIT License
- `README.md` — this file
- `gtbridge.mixins.json` — Mixin configuration
- `META-INF/MANIFEST.MF` — Manifest
- `META-INF/neoforge.mods.toml` — Mod metadata (modId: gtbridge, version: 1.0.0)
- `dev/leetech/gtbridge/GTBridge.class`
- `dev/leetech/gtbridge/GTKubeJSCompat.class`
- `dev/leetech/gtbridge/mixin/KJSCallWrapperMixin.class`

## What this does

GTCEu 7.0.2 calls KubeJS recipe event listeners through a class that was moved/renamed in newer KubeJS builds. This mod patches that call with a mixin so GTCEu recipes work correctly with KubeJS 2101.7.2+ without crashing with `NoClassDefFoundError: .../kubejs/bindings/event/ServerEvents`.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1+
- GTCEu 7.0.2+
- KubeJS 2101.7.2+

## Release

v1.0.0: https://github.com/antonovichkorp1985-maker/GTCEu-x-KubeJS/releases/tag/v1.0.0

Download `gtbridge-1.0.0.jar` from the Releases page.