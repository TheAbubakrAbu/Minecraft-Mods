# Minecraft Mods from iD Tech

**Minecraft Mods from iD Tech** is a collection of two **Minecraft Forge mods** written in **Java** that I made as a kid at **iD Tech** camps: a **Star Wars Mod** with lightsabers and a Darth Vader boss, and the **GEL Mod** with overpowered Gel gear, Thor's Hammer, a teleporter and a lot more. The instructors helped a lot with the code, so these are where I first saw Java rather than projects I wrote on my own.

![Minecraft Forge 1.8 and 1.11.2](https://img.shields.io/badge/Minecraft%20Forge-1.8%20%C2%B7%201.11.2-3C8527) ![iD Tech, 2016 to 2017](https://img.shields.io/badge/iD%20Tech-2016%E2%80%932017-6E40C9) ![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white) [![Latest release](https://img.shields.io/github/v/release/TheAbubakrAbu/Minecraft-Mods?color=0D96F6)](https://github.com/TheAbubakrAbu/Minecraft-Mods/releases/latest) [![License: MIT](https://img.shields.io/github/license/TheAbubakrAbu/Minecraft-Mods?color=97CA00)](LICENSE)

The **Star Wars Mod** was probably made in **summer 2016**, though nothing in its files can confirm it. The **GEL Mod** was made the week of **July 31 to August 4, 2017**, which its texture files record down to the minute. My first solo projects came later, in **10th grade in Fall 2021**: [Star Wars: Order 66](https://scratch.mit.edu/projects/566525662/) and the [Star Wars Datapad](https://github.com/TheAbubakrAbu/Star-Wars-Datapad).

| Mod | Minecraft | Made | What's in it |
|---|---|---|---|
| [Star Wars Mod](star-wars-mod/) | 1.8 | probably summer 2016 | 8 lightsabers, a Darth Vader boss, Cyber Crystal ores |
| [GEL Mod](gel-mod/) | 1.11.2 | July 31 to August 4, 2017 | Gel gear, Thor's Hammer, a teleporter, spreading mold, ketchup |

## About the Project

Both mods are kept exactly as they were built, along with their **source code, recovered from the jars**, and a sheet of every texture. Each mod's folder has its own README covering every item, block and mob, with exact stats, crafting recipes, and the bugs and leftovers hiding in the code.

```
star-wars-mod/
  1.8 Abubakr's Star Wars Mod.jar     the mod, as built
  textures.png                        every texture, enlarged
  src/main/java/                      the Java, recovered from the jar
  src/main/resources/                 textures, models and language files
gel-mod/
  1.11.2 Abubakr's GEL Mod.jar        the mod, minus Mojang's files
  textures.png
  src/main/java/
  src/main/resources/
```

### Key Features:

1. **[Star Wars Mod](star-wars-mod/) (Minecraft 1.8):**
   - Eight lightsabers, from **Luke Skywalker's** to **Grievous's**, which hits for 14 hearts.
   - **Darth Vader**, a 250-health boss whose touch gives you **Wither IV**.
   - **Cyber Crystal ore** that generates in hillsides and mountains.

2. **[GEL Mod](gel-mod/) (Minecraft 1.11.2):**
   - **Gel tools and armour**: a 19-damage sword, a pickaxe 25 times faster than diamond, and armour that gives **Strength VI**.
   - **Thor's Hammer**, which calls down lightning and a **power 20 explosion** up to 1,000 blocks away.
   - The **Blapple**, **The Sacred Mug** and a bottle of **Ketchup** that heals you forever.
   - A **Teleporter**, a **Speaker** that plays 493 sounds, and **Mr. Squeakers**.
   - A **Trampoline Block** and a block of **Mold** that slowly eats the world.

3. **Recovered Source Code:**
   - Decompiled from the jars, with all 886 of Minecraft's scrambled method names translated back so the code reads like normal Forge code.

## Development Context

Both mods are built on iD Tech's **starter code** (package `com.idtech`), which itself sits on Forge's example mod. That's why both still use the mod id `examplemod`, list `ExampleDude` as the author, and contain classes named after the template's examples, like a "Gel Zombie" that became Darth Vader and a "Lightning Hammer" that became Thor's Hammer.

### Challenges and Solutions:

- **Challenge:** The original source code didn't survive, only the built jars.
  - **Solution:** Decompiled them with [CFR](https://github.com/leibnitz27/cfr) 0.152, then translated Minecraft's scrambled names (like `func_77655_b`) back with the official MCP mappings (`stable_18` for 1.8 and `stable_32` for 1.11). The result is faithful to what was compiled; only the comments are gone, since the compiler never keeps them. The textures, models and language files are byte-for-byte what is inside the jars.

- **Challenge:** The build tool blanked every date inside the jars, so they all read December 31, 1969.
  - **Solution:** For GEL, Photoshop had saved its own timestamps inside the textures. Those edits land on five days in a row, Monday July 31 to Friday August 4, 2017, between about 9 am and 4:30 pm Pacific time: one week of camp. The Star Wars textures were saved without any dates, so that one comes from clues instead. It uses the last Forge build for Minecraft 1.8 (November 2015) and includes Kylo Ren's lightsaber (after *The Force Awakens* in December 2015), and the template had moved on to Minecraft 1.11 by January 2017. iD Tech runs mostly summer camps, so **summer 2016** is the best guess, but not a certainty.

- **Challenge:** The GEL jar was 4.7 MB, almost all of it 4,640 files of Mojang's own Minecraft 1.12 assets that the camp's build setup packed in by accident.
  - **Solution:** Removed that `assets/minecraft/` folder, taking the jar down to 148 KB. Everything else is the original bytes, and the mod never used those files, so it plays the same.

## Getting Started

- **Star Wars Mod:** Install [Forge for Minecraft 1.8](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.8.html) and put the jar in your `mods` folder.
- **GEL Mod:** Install [Forge for Minecraft 1.11.2](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.11.2.html) and put the jar in your `mods` folder.

Everything appears in the **creative menu**. The Star Wars Mod has no crafting recipes, and GEL's Gel Ore never generates, so in survival you'll see very little of either.

The `src/` folders have no Gradle setup, so they don't build on their own. They're there to be read; the jars are what runs.

## Credits and Acknowledgments

- **Starter Code and Instruction:** [iD Tech](https://www.idtech.com/) and its camp instructors.
- **Mod Loader:** [Minecraft Forge](https://files.minecraftforge.net/).
- **Minecraft:** Mojang Studios and Microsoft.
- **Star Wars IP and Inspiration:** The Walt Disney Company and Lucasfilm LTD.
- **Decompiler:** [CFR](https://github.com/leibnitz27/cfr) by Lee Benfield.

## License

This project is licensed under the [MIT License](LICENSE). You are free to use, modify, and distribute the code with proper attribution.

## Feedback

I'd love to hear your thoughts! Feel free to open an issue or contact me directly.

## Contact

For inquiries, reach out via:
- **Email**: contact@abubakrelmallah.com
- **Website**: [abubakrelmallah.com](https://abubakrelmallah.com/)
- **LinkedIn**: [linkedin.com/abubakr](https://www.linkedin.com/in/abubakr-elmallah-416a0b273/)

Created by **Abubakr Elmallah**
