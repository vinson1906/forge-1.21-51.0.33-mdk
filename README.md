# Minecraft Forge Modding — Alexandrite Mod

A general-purpose `README.md` for a **Minecraft Forge** mod project. This is written for a **Forge 1.21** / **Forge 51.0.33 MDK**-style workspace (`forge-1.21-51.0.33-mdk`) and highlights the two changes made today.

> **Note:** The GitHub repository `https://github.com/vinson1906/forge-1.21-51.0.33-mdk` is not publicly accessible (GitHub returns **404 Page not found**), so this README is a clean template based on standard Minecraft Forge MDK structure and the details you provided. Fill in project-specific details, license, and mod metadata before publishing.

---

## Overview

This is a Minecraft mod built with **Minecraft Forge**. It adds custom content to Minecraft, including a new **item** and a new **block**.

- **Mod loader:** Minecraft Forge
- **Minecraft version:** 1.21
- **Forge version:** 51.0.33
- **Project type:** Forge MDK (Mod Development Kit)
- **Java version:** Java 21 recommended for Minecraft 1.21
- **Build system:** Gradle

---

## Today's Progress

Two things were done today:

1. **Created a new block** inside Minecraft.
2. **Created a new item called `alexandrite` and a new block called `alexandrite_block`** inside Minecraft.

### Features

- ✅ **Alexandrite** — custom item named `alexandrite`.
- ✅ **Alexandrite Block** — custom block named `alexandrite_block`, usually with a matching block item so it can be held, placed, mined, and displayed in inventories.
- ✅ Standard Forge mod structure with item/block registration.
- ✅ Data-driven assets for textures, models, recipes, loot tables, and language entries where applicable.

### Suggested in-game names

| Type | Registry name | Display name |
|------|---------------|--------------|
| Item | `alexandrite` | Alexandrite |
| Block | `alexandrite_block` | Alexandrite Block |

---

## Requirements

Install these before building:

- **Java Development Kit (JDK) 21**  
  Minecraft 1.21 runs on Java 21. Verify with:

  ```bash
  java -version
  ```

- **Minecraft Forge 51.0.33** for **Minecraft 1.21**  
  Download the Forge MDK from the official Forge website: `https://files.minecraftforge.net/`

- **Gradle**  
  The project includes a Gradle wrapper (`gradlew` / `gradlew.bat`); you usually do not need to install Gradle manually.

- **IDE (recommended)**  
  IntelliJ IDEA or Eclipse with Gradle support.

---

## Project Structure

A typical Forge MDK workspace looks like this:

```text
.
├── build.gradle
├── gradle.properties
├── settings.gradle
├── gradlew
├── gradlew.bat
├── README.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── net/
│   │   │       └── vinson/
│   │   │           └── tutorialmod/
│   │   │               ├── TutorialMod.java
│   │   │
│   │   └── resources/
│   │       ├── META-INF/
│   │       │   └── mods.toml
│   │       ├── pack.mcmeta
│   │       └── assets/
│   │           └── yourmod/
│   │               ├── blockstates/
│   │               ├── models/
│   │               │   ├── block/
│   │               │   └── item/
│   │               ├── textures/
│   │               │   ├── block/
│   │               │   └── item/
│   │               ├── lang/
│   │               │   └── en_us.json
│   │               └── recipes/
│   └── generated/
└── run/
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/vinson1906/forge-1.21-51.0.33-mdk.git
cd forge-1.21-51.0.33-mdk
```

> If you are using your own local MDK folder, `cd` into that folder instead.

### 2. Configure the mod

Edit `gradle.properties` and `src/main/resources/META-INF/mods.toml`.

Example `gradle.properties` values:

```properties
mc_version=1.21
forge_version=51.0.33
mod_id=yourmod
mod_name=Your Mod Name
mod_version=1.0.0
mod_group_id=com.example.yourmod
```

Example `mods.toml` basics:

```toml
modLoader="javafml"
loaderVersion="[51,)"
license="All rights reserved"

[[mods]]
modId="yourmod"
version="${file.jarVersion}"
displayName="Your Mod Name"
authors="Your Name"
description="Adds Alexandrite and Alexandrite Block to Minecraft."
```

### 3. Generate IDE runs

Use the Gradle wrapper for your OS.

**Windows:**

```bat
.\gradlew.bat genEclipseRuns
.\gradlew.bat genIntellijRuns
```

**Linux/macOS:**

```bash
./gradlew genEclipseRuns
./gradlew genIntellijRuns
```

### 4. Run Minecraft

**Windows:**

```bat
.\gradlew.bat runClient
.\gradlew.bat runServer
```

**Linux/macOS:**

```bash
./gradlew runClient
./gradlew runServer
```

### 5. Build the mod JAR

**Windows:**

```bat
.\gradlew.bat build
```

**Linux/macOS:**

```bash
./gradlew build
```

The built JAR is generated in `build/libs/`.

---

## Adding Alexandrite and Alexandrite Block

This section is a general checklist for the two features added today. Exact package names and class names should match your project.

### Item: `alexandrite`

Typical steps:

1. Create/register an item in `ModItems`.
2. Add a texture at `src/main/resources/assets/<mod_id>/textures/item/alexandrite.png`.
3. Add an item model at `src/main/resources/assets/<mod_id>/models/item/alexandrite.json`.
4. Add a language entry in `src/main/resources/assets/<mod_id>/lang/en_us.json`.
5. Optionally add recipes, creative tab placement, or loot tables.

Example registry name:

```text
<mod_id>:alexandrite
```

Example language entry:

```json
{
  "item.<mod_id>.alexandrite": "Alexandrite"
}
```

### Block: `alexandrite_block`

Typical steps:

1. Create/register a block in `ModBlocks`.
2. Add a matching **block item** so the block can be held in inventory.
3. Add a blockstate JSON in `blockstates/alexandrite_block.json`.
4. Add block model JSON in `models/block/alexandrite_block.json`.
5. Add block item model JSON in `models/item/alexandrite_block.json`.
6. Add texture(s) in `textures/block/`.
7. Add a language entry.
8. Add a loot table if the block should drop itself when mined.
9. Add mining tags if needed (e.g. `mineable/pickaxe`, `needs_stone_tool`, etc.).
10. Optionally add a recipe to craft `alexandrite_block` from `alexandrite`.

Example registry name:

```text
<mod_id>:alexandrite_block
```

Example language entries:

```json
{
  "block.<mod_id>.alexandrite_block": "Alexandrite Block",
  "item.<mod_id>.alexandrite_block": "Alexandrite Block"
}
```

---

## Resource Checklist

For every new item/block, make sure the required resources exist.

### Item checklist

- `assets/<mod_id>/models/item/<name>.json`
- `assets/<mod_id>/textures/item/<name>.png`
- `assets/<mod_id>/lang/en_us.json`
- Optional recipe in `assets/<mod_id>/recipes/`
- Optional creative tab placement in Java

### Block checklist

- `assets/<mod_id>/blockstates/<name>.json`
- `assets/<mod_id>/models/block/<name>.json`
- `assets/<mod_id>/models/item/<name>.json`
- `assets/<mod_id>/textures/block/<name>.png`
- `assets/<mod_id>/lang/en_us.json`
- `data/<mod_id>/loot_tables/blocks/<name>.json`
- Optional `data/minecraft/tags/blocks/mineable/*.json`
- Optional `data/minecraft/tags/blocks/needs_*_tool.json`
- Optional recipe in `data/<mod_id>/recipes/`

---

## Development Workflow

1. Edit Java source in `src/main/java`.
2. Edit assets/data in `src/main/resources`.
3. Run `./gradlew runClient` or `.\gradlew.bat runClient`.
4. Test item/block registration in-game.
5. Check `/give` or creative inventory for `<mod_id>:alexandrite` and `<mod_id>:alexandrite_block`.
6. Reload resources with `F3 + T` if only assets changed.
7. Build with `./gradlew build` or `.\gradlew.bat build`.
8. Commit source/resources; do not commit generated runtime folders unless your project requires it.

---

## Suggested Git Ignore

```gitignore
.gradle/
build/
run/
out/
.idea/
*.iml
*.ipr
*.iws
.vscode/
.DS_Store
```

---

## Testing

- Launch a client with `runClient`.
- Launch a server with `runServer`.
- Verify no Forge registration errors in logs.
- Verify `alexandrite` appears as an item.
- Verify `alexandrite_block` can be placed, mined, dropped, and displayed.
- Verify models/textures load without missing texture warnings.
- Verify language keys render correctly.
- Verify recipes/loot tables if added.

---

## Contributing

1. Fork the repository.
2. Create a feature branch.
3. Make your changes.
4. Run the game/build to verify.
5. Commit with a clear message.
6. Open a pull request.

---

## License

No license has been specified in this template. Choose and add a `LICENSE` file before publishing.

Examples: MIT, Apache-2.0, GPL-3.0, or "All rights reserved."

---

## Useful Links

- Minecraft Forge: `https://files.minecraftforge.net/`
- MinecraftForge GitHub: `https://github.com/MinecraftForge/MinecraftForge`
- Forge documentation: `https://docs.minecraftforge.net/`
- Gradle documentation: `https://docs.gradle.org/`

---

## Credits

- Minecraft Forge team
- Minecraft by Mojang Studios
- Mod author: your name/team

---

## Mod Content Added Today

- `alexandrite` — new item called **Alexandrite**.
- `alexandrite_block` — new **Alexandrite Block** inside Minecraft.
