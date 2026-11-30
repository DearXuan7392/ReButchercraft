# ReButchercraft

<p align="center">
  <img src="https://raw.githubusercontent.com/lipis/flag-icons/main/flags/4x3/us.svg" width="18" valign="middle"> <b>English</b> | 
  <a href="./README_CN.md"><img src="https://raw.githubusercontent.com/lipis/flag-icons/main/flags/4x3/cn.svg" width="18" valign="middle"> 简体中文</a>
</p>

---

> Killing an animal nets barely a few bits, maybe some meat and a few leathers, and then the rest just disappears. Such a waste!

This is a port of [Butchercraft](https://github.com/Lance5057/Butchercraft) to modern Minecraft versions, adapted for both Fabric and NeoForge.

<font color='red' size=4>This project was completed entirely by **AI**. The author performed only limited testing and did not review the code. Please assess the risks yourself before deciding whether to use it!</font>

| | Link |
|--|------|
| Original project (NeoForge, 1.21+) | https://github.com/Lance5057/Butchercraft |
| Original project on Modrinth | https://modrinth.com/mod/butchercraft |

## Features

Butchercraft adds a complete butchering system that breaks down entire animals from slaughter to cooking, yielding far more than vanilla:

- **Butcher Knife**: A razor-sharp dedicated blade for swiftly slaughtering animals and cutting through meat
- **Meathook**: A row of metal hooks for hanging carcasses, making it much easier to break down large creatures
- **Butcher Block**: A wooden table for butchering small animals and cutting things up with a knife
- **Meat Grinder**: Grinds meat into mince, and even doubles as a sausage stuffer
- **New foods**: Tons of new types of meat with matching dishes (the original project integrates with [Extra Delight](https://modrinth.com/mod/extradelight))

For modpack makers: the model animations of meathooks/butcher blocks and the butcher knife's loot tables can all be extended via JSON datapacks.

## Building

- Java 25
- Gradle 9.2 (wrapper included)

```bash
./gradlew :fabric:build :neoforge:build
```

Build output goes to `target/<version>+mc<MC version>/`:

- `ReButchercraft-<version>+mc26.1.2-fabric.jar`
- `ReButchercraft-<version>+mc26.1.2-neoforge.jar`

## Project Structure

```
├── buildSrc/      # Shared Gradle plugins (butchercraft-common / butchercraft-loader)
├── common/        # Cross-loader code (vanilla API + platform bridge only)
│   └── src/main/java/com/lance5057/butchercraft/
│       ├── platform/          # Cross-platform registry bridge (Registrar / RegistrySupplier / Services)
│       └── platform/items/    # Cross-platform inventories (ModItemStackHandler)
├── fabric/        # Fabric-specific (entrypoint, platform impl, fabric.mod.json)
├── neoforge/      # NeoForge-specific (entrypoint, event classes, FluidType, neoforge.mods.toml)
└── target/        # Build output
```

## Known Limitations (26.1 Migration)

- datagen system (data package) not yet migrated due to major 26.1 API changes; backed up in development history
- JEI recipe list registration pending adaptation to the 26.1 RecipeDisplay sync system (recipe categories registered)
- Standalone block model rendering (meathook animation model) pending migration to ModelEvent.RegisterStandalone
- Fabric-side mob loot table clearing uses reflection (NeoForge side goes through an AccessTransformer)

## License & Credits

This project and the original are both licensed under [CC-BY-NC-SA-4.0](./LICENSE.md):

- **Original author**: [Lance5057](https://github.com/Lance5057)
- **Original contributors**: Alan199921, Belathus, DivineAspect, FreneticScribbler, Lanse505, ParadigmOne, RoyalJelly, Skysom, unilock
- **26.1 port & adaptation**: [DearXuan7392](https://github.com/DearXuan7392)

Per the license terms, distributing or modifying this project requires attribution to the original author, indication of changes, sharing under the same license (CC-BY-NC-SA-4.0 or later), and non-commercial use only.
