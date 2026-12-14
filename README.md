# GTCEu x KubeJS

## Description
GTCEu x KubeJS mod integration featuring ChemMod progression (M0-M8), quest system from physical to AR, and custom recipes.

## Installation
1. Install Minecraft 1.21.1 with NeoForge
2. Install GTCEu and KubeJS mods
3. Install ChemMod dependency
4. Run the game once to generate config files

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

## Quest System
Physical → Digital → AR progression using FTB Quests:
- M0-M2: Physical quest book
- M3-M5: Digital quests on device
- M6+: AR overlays

## Integration
- Aeronautics Plus via read-only API
- JEI/EMI integration for quest display
- Energy: Forge Energy (FE) via Create: Power Grid

## License
MIT