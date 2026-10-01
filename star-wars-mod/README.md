# Star Wars Mod

My first Minecraft mod, made at an iD Tech camp, probably in summer 2016 (nothing in the files can confirm it): eight lightsabers, a Darth Vader boss, and a crystal ore that pokes out of hillsides.

| | |
|---|---|
| Minecraft | 1.8 |
| Forge | 11.14.4.1577 |
| Mod id | `examplemod` (the Forge template's) |
| Adds | 10 items, 2 blocks, 1 mob, 1 world generator |
| Recipes | none |
| Code | 17 Java files, 513 lines |

![Every texture in the Star Wars mod, enlarged](textures.png)

## Lightsabers

Eight lightsabers, each a sword with its own texture, all in the Combat tab of the creative menu. There are no crafting recipes in this mod at all, so creative is the only way to get one.

In Minecraft 1.8 a sword does 4 damage plus its material's bonus. Four of the sabers use diamond. The other four use custom materials made just for them, with a durability of -1, which Minecraft reads as "never breaks".

| Lightsaber (in-game name) | Material | Damage | Hearts | Durability | Texture |
|---|---|---|---|---|---|
| Luke Skywalker's Lightsaber | Diamond | 7 | 3.5 | 1,561 | green |
| Obi Wans's Lightsaber | Diamond | 7 | 3.5 | 1,561 | blue |
| Darth Vader's Lightsaber | Diamond | 7 | 3.5 | 1,561 | red |
| Mace Windu's Lightsaber | Diamond | 7 | 3.5 | 1,561 | purple |
| Kylo Ren's Lightsaber | `KS` | 10 | 5 | unbreakable | red, with crossguard |
| Darth Maul's Lightsaber | `M` | 12 | 6 | unbreakable | red, double-bladed |
| Jedi Guardian's Lightsaber | `GS` | 12 | 6 | unbreakable | yellow, double-bladed |
| **Grievous's Lightsabers** | `G` | **28** | **14** | unbreakable | green and teal |

Grievous's sabers hit four times harder than Luke's. A zombie has 20 health, so they kill one in a single swing.

A few details from the code:

- The custom materials have an enchantability of 1 (diamond's is 10), so the four unbreakable sabers get the weakest possible enchantments from an enchanting table.
- Maul's and the Jedi Guardian's sabers are drawn longer in third person: their models stretch them to 2.2 times normal height, against 1.2 for the others.
- "Obi Wans's" with the doubled s is how the language file spells it, so that is what the game shows.
- The Grievous texture file is named `GREVIOUS LOL.png`, and the Jedi Guardian's is `JEDIGAURDIAN.png`.

## Darth Vader, the boss

A custom mob with its own skin, holding Darth Vader's lightsaber. It has a green spawn egg with red spots in the Miscellaneous tab and never spawns naturally, so the egg is the only way to meet him.

| | Darth Vader | A zombie, for comparison |
|---|---|---|
| Health | **250** (125 hearts) | 20 |
| Speed | 0.30 | 0.23 |
| Damage per hit | 2 (1 heart) | 3 on normal |
| On touch | **Wither IV for 15 seconds** | nothing |

### How he fights

His AI, in priority order:

1. Swim, so he doesn't drown.
2. Walk at you and attack when he reaches you.
3. Wander around when there's nothing to chase.

He fights back against anything that hits him, and otherwise hunts the nearest player.

### The Wither is the real weapon

His lightsaber is only for show. The code tells the game to *draw* the saber in his hand but never actually equips it, so his hits use the default mob damage of 2, a single heart.

The danger is touching him. Every tick you're in contact, he gives you Wither IV for 15 seconds, refreshed for as long as you stay touching. Wither IV deals 1 damage every quarter second, so a full 15 seconds of it is 60 damage: three times a player's 20 health. Unlike poison, Wither can kill. So brushing against him once and walking away is still fatal unless you drink milk or he's killed fast.

The code also checks whether your health has dropped below 1 and sets it to 0 if so, which does nothing the game wouldn't already do.

### His name

Inside the code he is still `EntityGelZombie`, the iD Tech template's example "Gel Zombie", and he is registered as `CustomMob`. The language file names him Darth Vader, but under the key for `EntityGelZombie` rather than `CustomMob`, so the game most likely never finds the name and shows the raw key (`entity.examplemod.CustomMob.name`) instead. The iD Tech template's own language file (a copy survives in the GEL mod) uses that same `EntityGelZombie` key for its Gel Zombie, so the key came from the template.

He drops nothing when killed.

## Cyber Crystals

Two crystal ores, each dropping a matching crystal. Like the lightsabers, the crystals have no recipes, so they don't do anything once you have them.

| | Blue Cyber Crystal ore | Red Cyber Crystal ore |
|---|---|---|
| Generates | **yes**, in the Overworld | **no** |
| Hardness | 16 (stone is 1.5, obsidian 50) | 16 |
| Blast resistance | 20 | 20 |
| Needs | any pickaxe | any pickaxe |
| Drops | 1 Blue Cyber Crystal | 1 Red Cyber Crystal |
| Texture | light blue swirls | orange with red flecks |

### Where Blue Cyber Crystal ore spawns

In every Overworld chunk, the generator makes 5 attempts. Each one picks a random spot between y 64 and 95 and places a vein of 5 to 9 blocks, replacing only stone.

Sea level is 63, so every vein is above it. Underground ores in vanilla Minecraft sit far lower (diamonds below 16), so this one shows up in hillsides, cliffs and mountains instead, often visible from the surface. The generator also has an empty slot for the Nether, left over from the template.

### The red one

Red Cyber Crystal ore exists, has a texture, drops a Red Cyber Crystal, and sits in the creative menu. It was never added to the world generator, so it never spawns.

## Leftovers in the code

The mod was built by copying and renaming the template's examples, and some of the old names survived:

- **Luke's lightsaber is registered as `LightningHammer`**, the template's example item. The other seven sabers were made by copying it, so all eight are instances of the class `ItemLightningHammer`.
- **The Blue Cyber Crystal ore's class is `BlockHotCoals`**, from the template's Hot Coals block, and it's registered as `HotCoals`.
- **The Red Cyber Crystal ore is registered as `ItemRedCyberCrystal`**, an item's name, even though it's a block. That's probably why the actual red crystal item ended up as `RealRedCyberCrystal`.
- **`CloneGun`**, a clone trooper blaster, is written but never registered, so it never made it into the game. It's an exact copy of the lightsaber class, still named `LightningHammer` inside.
- **A second `RedCyberCrystalOre` class** sits in the `item` package, an unused first draft of the one in `block`.
- **A spare texture**, `items/ItemRedCyberCrystal.png`, is a copy of the red ore's block texture that nothing points to.
- **`mcmod.info`** still says "Example Mod", "Example placeholder mod." and `ExampleDude`.

## Code tour

```
com/idtech/
  BaseMod.java                  the mod's entry point; runs everything below at startup
  item/
    ItemMod.java                creates and registers the sabers, crystals and custom materials
    ItemLightningHammer.java    the sword class every lightsaber uses
    ItemBlueCyberCrystal.java   the blue crystal item
    ItemRedCyberCrystal.java    the red crystal item
    CloneGun.java               the blaster that was never registered
    RedCyberCrystalOre.java     unused draft of the red ore
  block/
    BlockMod.java               registers both ores
    BlockHotCoals.java          the Blue Cyber Crystal ore
    RedCyberCrystalOre.java     the Red Cyber Crystal ore
  entity/
    EntityMod.java              registers Darth Vader and his spawn egg
    EntityGelZombie.java        Darth Vader: health, speed, AI, the Wither touch
    RenderGelZombie.java        draws him with the zombie model and his own skin
  world/
    WorldMod.java               registers the ore generator
    WorldGeneratorOre.java      places the Blue Cyber Crystal veins
  proxy/
    ClientProxy.java            hooks up Vader's renderer on the client
    CommonProxy.java            the server-side stand-in, which does nothing
```

## Assets

Everything is in `src/main/resources/assets/examplemod/`:

| | Files |
|---|---|
| Item textures | 11 (16 × 16, except the spare 32 × 32 red ore copy) |
| Block textures (32 × 32) | 2 |
| Mob skin (64 × 64) | 1 |
| Item and block models | 14 |
| Blockstates | 2 |
| Language file | 1 (`en_US.lang`) |

The ore textures are 32 × 32, twice Minecraft's usual resolution, so they look sharper than the blocks around them.
