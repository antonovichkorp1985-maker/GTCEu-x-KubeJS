# GTCEu x KubeJS Bridge

## Description
Bridges GTCEu 7.0.2 (1.21.1) to KubeJS 2101.7.2+: reroutes the single KJSCallWrapper.recipeEventHasListeners() call to the relocated KubeJS class via a mixin + reflection (works with old and new KubeJS layouts). Fixes GregTech-Modern issue #4113 until an official 1.21.1 release ships it.

## License
MIT

## Repository Structure
- `LICENSE` — MIT License
- `README.md` — this file
- `src/main/resources/kubejs/init/init.js` — KubeJS init script (quest book on spawn)
- `src/main/resources/kubejs/scripts/chemmod_quests.js` — quest scripts by ChemMod phase
- `src/main/resources/kubejs/scripts/data/chemmod/recipes.js` — custom ChemMod recipes
- `mcfunction/events/player_spawn.mcfunction` — player spawn mcfunction events
- `.gitignore` — ignored files

## Quest System (ChemMod progression)
Physical → Digital → AR using FTB Quests:
- M0-M2: Physical quest book
- M3-M5: Digital quests on device
- M6+: AR overlays

## ChemMod Progression (M0-M8)
- **M0**: CLI core, 5 reactions (autobus)
- **M1**: Data-defined rules
- **M2**: 10 tanks + data component + RU/EN
- **M3**: First reactor (acetic acid, 1 Hz)
- **M4**: WorldGasField (diffusion, buoyancy, reactions in cell), O2 < 19.5% warning
- **M5**: Sidecard/bridges (Go sandbox, KubeJS hooks, Mekanism/GT bridges)
- **M6**: Radiation (nuclides, dosimeter, ranges)
- **M7**: Sensors, telemetry, molecule designer
- **M8+**: World layers

## Integration
- Aeronautics Plus via read-only API
- JEI/EMI integration for quest display
- Energy: Forge Energy (FE) via Create: Power Grid