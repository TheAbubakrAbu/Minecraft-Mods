# GEL Mod

My second Minecraft mod, made at an iD Tech camp the week of July 31 to August 4, 2017. It's built around Gel, a material that makes absurdly strong tools and armour, plus a pile of other ideas: Thor's Hammer, a teleporter, a trampoline, a block of mold that eats the world, and a bottle of ketchup that heals you forever.

| | |
|---|---|
| Minecraft | 1.11.2 (the mod accepts any 1.11) |
| Mod id | `examplemod` (the Forge template's) |
| Adds | 15 items, 5 blocks |
| Recipes | 16 that work, 4 that craft nothing (see [Recipes](#recipes)) |
| Code | 30 Java files, 1,487 lines |

![Every texture in the GEL mod, enlarged](textures.png)

## Gel

Gel Ingots are the core material, and they come from one place: **Gel Ore**. Gel Ore has no world generation and no recipe, so it never appears in survival. Every Gel recipe below works, but in practice the Gel gear is creative-only.

| | Gel Ore |
|---|---|
| Hardness | 20 (stone is 1.5, obsidian 50) |
| Light | glows; the code asks for 10 times the brightest light Minecraft supports |
| Tool | any, even your hand (about 30 seconds); a pickaxe is far faster |
| Drops | 1 Gel Ingot |
| Texture | a stone castle wall with bright blue cracks drawn in |
| Creative tab | Miscellaneous |

## Tools and weapons

In Minecraft 1.11 a sword does 3 damage plus its material's bonus, and a diamond sword does 7. Every tool here has its own custom material.

| Item | Damage | Durability | Mining speed | Enchantability | Special |
|---|---|---|---|---|---|
| Gel Sword | **19** | 5,000 | | 11 | |
| Gel Pickaxe | 8 | 5,000 | **200** (diamond is 8) | 3 | |
| Thor's Hammer | 14 | **100,000** | | 11 | right-click: lightning and a huge explosion |
| Fire Sword | 9 | 2,500 | | 7 | right-click: lightning |

For comparison, diamond gear has 1,561 durability and an enchantability of 10.

### Gel Sword

Nineteen damage is nearly three diamond swords. With the Strength VI from Gel armour on top, each hit does 37.

### Gel Pickaxe

It mines **25 times faster than diamond**. That's fast enough to break stone, every ore and most other blocks instantly, and even obsidian takes under half a second. As a weapon it does 8 damage, one more than a diamond sword.

### Thor's Hammer

Right-click and it finds the block you're looking at, up to **1,000 blocks** away, then calls down a lightning bolt and sets off a **power 20 explosion** there. TNT is power 4 and a charged creeper is 6, so each click blows a crater the size of a house and breaks whatever blocks are in it. If you're looking at something close by, you're inside the blast.

There's no cooldown and right-clicking doesn't use durability, so you can fire it as fast as you can click. Its 100,000 durability only drains when you use it as a sword.

### Fire Sword

Despite the name, its power is the same lightning as Thor's Hammer, without the explosion. The only fire is what the lightning starts. The code still has the explosion function and a leftover line, `destroyBlocks = false`, so it looks like it began as a copy of the hammer with the explosion taken out.

## Gel armour

A full set of four pieces with diamond's protection, durability and enchantability. Worn, every piece gives you **Strength VI**: +18 damage on every melee hit.

The catch is how long it lasts. The effect is applied for 999,999,999 ticks, about 1.6 years of play, and refreshed every tick you wear it. **Taking the armour off doesn't remove it.** Once you've worn a Gel piece for a moment, you keep Strength VI until you drink milk or die.

The armour has its own worn textures (`custom_armor_layer_1.png` and `_2.png`), bright blue like the items.

A custom Gel armour material is also defined in the code but never used:

| | Helmet | Chestplate | Leggings | Boots | Total |
|---|---|---|---|---|---|
| Diamond (what the armour uses) | 3 | 8 | 6 | 3 | 20 |
| Gel (defined, unused) | 10 | 10 | 15 | 10 | 45 |

Minecraft's damage formula stops counting armour past 20 points (80% protection), so most of the Gel numbers would have been wasted.

## Food

### Blapple

A golden apple surrounded by eight diamonds. It fills 5 hunger shanks, can be eaten even when you're full, and wolves will eat it too. Eating one gives you, for **8 minutes and 20 seconds**:

| Effect | Level | What that means |
|---|---|---|
| Regeneration | VI | heals 10 hearts a second |
| Absorption | VI | 12 extra golden hearts |
| Resistance | IV | blocks 80% of damage |
| Strength | VI | +18 melee damage |
| Speed | VI | +120% walking speed |
| Fire Resistance | | immune to fire and lava |

### The Sacred Mug

Fills your entire hunger bar, heals you to full health, and puffs out purple dragon's breath particles. It's always edible.

### Ketchup

Right-click to heal **5 hearts** in a burst of red dust. It's not food in the eating sense: right-clicking doesn't use it up, and there's no cooldown. One bottle of ketchup is unlimited healing, as fast as you can click.

## Gadgets

### Teleporter

Right-click to teleport onto the block you're looking at, up to 100 blocks away, with the ender pearl throwing sound and a cloud of 500 enchanting-table glyphs. It never runs out. If you're looking at the sky there's nothing to land on, so you get the sound and the glyphs and stay where you are.

### Speaker

Every right-click plays the next sound from a list of **493 Minecraft sounds** and prints its code name in chat (`AMBIENT_CAVE`, `BLOCK_ANVIL_BREAK`, `BLOCK_ANVIL_DESTROY`...). The list runs alphabetically and stops at `ENTITY_ZOMBIE_VILLAGER_STEP`, so it has no item, music disc, UI or weather sounds. After the last one it loops back to the start.

The position in the list belongs to the item type, not to each Speaker, so every Speaker in the world shares one counter.

### Mr. Squeakers

A yellow squeaky ball. Right-click and it says "Squeak!" in chat with a bat's squeak. Its recipe is broken (see below), so it's creative-only.

## Blocks

| Block | Hardness | Light | Drops | Tool |
|---|---|---|---|---|
| Gel Ore | 20 | glows | Gel Ingot | pickaxe best |
| Hot Coals | 10 | glows | Coal | pickaxe best |
| Bread Deposit | 0, breaks instantly | | Bread | any |
| Trampoline Block | 0 at first, then 10 | none at first, then 7 | **nothing** | pickaxe best |
| Mold | 0 at first, then 5 | none at first, then 7 | **nothing** | shovel best |

Every block in the mod has a collision box shrunk by a tenth of a block on each side, a quirk of the template, so you sink slightly into the top of all of them.

### Trampoline Block

Walking onto it gives you a strong upward push, launching you far higher than a normal jump. It doesn't cushion the landing like a slime block would, so big bounces can cost a little fall damage.

Its hardness and glow are set inside the code that runs when something walks on it, not when the block is created. So until the first time anything steps on a Trampoline Block, every Trampoline Block breaks instantly and gives off no light. It drops nothing when broken.

### Mold

Mold spreads. On every random tick (about once a minute per block, on average), it picks a neighbouring space and turns it into more mold. It doesn't check what's there, so it grows into **air, water, lava, chests, even bedrock**: anything. Each new block spreads too, so a single block of Mold grows into an ever-expanding lump that never stops.

It doesn't spread evenly. The code picks east-west first and only falls through to the other directions when that comes up empty, so two thirds of its growth goes east or west, two ninths up or down, and only 2 in 27 north or south. Left alone, a Mold patch stretches into a long east-west bar.

Like the Trampoline Block, its hardness is only set once it first spreads, and it drops nothing when broken.

### Hot Coals

A glowing block of embers that drops coal. The code asks for 5 times Minecraft's maximum brightness.

### Bread Deposit

An ore you can mine for bread, which is to say a block of stone with a loaf drawn on it. It breaks instantly and drops one Bread.

## Recipes

In these grids, `·` is an empty slot.

### Gel gear

```
Gel Sword         Gel Pickaxe       Thor's Hammer
· I ·             I I I             N R N
· I ·             · S ·             · I ·
· S ·             · S ·             · I ·

I = Gel Ingot   S = Stick   N = Nether Star   R = Redstone Repeater
```

```
Gel Helmet        Gel Chestplate    Gel Leggings      "Gel Boots"
I I I             I · I             I I I             · · ·
I · I             I I I             I · I             I · I
· · ·             I I I             I · I             I · I
```

The boots recipe was written to make a **Gel Helmet**, so the boots can't be crafted and the helmet has two recipes.

### Weapons and food

```
Fire Sword        Blapple           The Sacred Mug    Ketchup
· F ·             D D D             · P ·             · A ·
· F ·             D G D             · P ·             · T ·
· S ·             D D D             · B ·             · B ·

F = Flint and Steel   D = Diamond   G = Golden Apple   P = Potion (any, water bottles work)
B = Glass Bottle      A = Apple     T = Potato
```

### Gadgets and blocks

```
Teleporter
E E E
· S ·
· S ·             E = Ender Pearl
```

| Result | Ingredients, any arrangement |
|---|---|
| Hot Coals | Block of Coal + Torch |
| Bread Deposit | Stone + Bread |
| Trampoline Block | Slime Block + Milk Bucket + Poppy (you get the bucket back) |
| 2 Hot Coals | smelt a Block of Coal in a furnace |

### The recipes that do nothing

Four recipes look up their result by name using a lookup that only knows the simplest kind of item. When the name isn't there, the result is empty, so the recipe crafts nothing:

| Recipe | Why it's empty |
|---|---|
| Mr. Squeakers (Gold Ingot + Slimeball) | asks for "Mr. Squeaks", a name that doesn't exist |
| Thor's Hammer with Iron Ingots in place of Gel | Thor's Hammer isn't in that lookup |
| The Sacred Mug, twice more | the Mug isn't in that lookup either (its first recipe, above, works) |

The Gel Ingot version of Thor's Hammer is also registered twice, identically.

## How the template works

GEL is built on iD Tech's 2017 starter code, which is more elaborate than the older one the Star Wars mod used. Its core is two classes, `QuickItem` and `QuickBlock`:

- **To make an item or block, you write a small class.** Extend `QuickItem` or `QuickBlock`, set a name, a texture and a creative tab, and optionally override `onRightClick`, `onEntityWalk` or `onRandomTick`. All of Mr. Squeakers is a 22-line file, `ItemSqueakyBall`.
- **Registration is automatic.** At startup the template scans its own package for every `QuickItem` and `QuickBlock` subclass, creates one of each and registers it.
- **The asset files write themselves.** On every launch, `JSONManager` writes a model JSON for each item and block, and `LanguageLocalization` rebuilds `en_US.lang` from `en_US_custom.lang` plus every Quick item's name.
- **Helper methods** like `findBlockAtCursor`, `createLightningBolt`, `createExplosion`, `moveToBlock`, `spawnParticles` and `playSound` make most of the powers above one or two lines each.

The bigger items (the Gel tools, armour, Thor's Hammer, Fire Sword, Blapple and Mug) don't fit the Quick pattern, so they're written as full Forge classes and registered by hand in `ItemMod`.

### A side effect of the self-writing assets

The asset writer saves its files to `../src/main/resources/`, relative to wherever the game is running. On the camp computer that was the project's own source folder, which is how the files got into the jar. In a normal Minecraft install, it should instead create a `src/main/resources/assets/examplemod/` folder full of JSON files one level above your game folder, every time you launch.

## Name history

Because the asset writer creates a new JSON file for every name an item ever had, and never deletes the old ones, the jar keeps a record of the renames:

| Final name | Earlier names left in the files |
|---|---|
| Ketchup | Fancy Sauce, and the template's Structure Gel (its class is still `ItemStructureGel`) |
| Mr. Squeakers | Squeaky Ball, Mr. Squeaker, Mr. Squeaks |
| Gel Ore | Building Block (its class is still `BlockBuilding`), Castle Wall, Gell Ore, Gell Block |
| Trampoline Block | Rubber Block (its class is still `BlockRubber`) |
| Thor's Hammer | the template's Lightning Hammer (its class is still `ItemLightningHammer`) |
| The Sacred Mug | the template's Mug |
| Teleporter | the template's Teleport Rod (its class is still `ItemTeleportRod`) |

The template's own language file survives too, as `en_US.lang.orig`, listing its examples: Lightning Hammer, Mug, Structure Gel, Teleport Rod, Water Gun, Explosion Amulet, Structure Growth, Hot Coals and a Gel Zombie. So several GEL items began as the template's examples, renamed and reworked, and the Gel Zombie is the same one that became Darth Vader in the Star Wars mod.

## Leftovers in the files

- **Unused textures**: a Gel Axe, Structure Gel, an Explosion Amulet, a Water Gun, a Building Block, and several plain or duplicate block textures.
- **A line of Java in the language file**: `itemFireSword = new ItemFireSword`, pasted in by mistake. Minecraft ignores it.
- **`WorldMod`** has a ready-made function for adding a custom biome. Nothing calls it.
- **Two Windows `Thumbs.db` files** in the jar, so the mod was built on a Windows PC. They're in the jar but left out of `src/`.
- **`mcmod.info`** still says "Example Mod", "Example placeholder mod." and `ExampleDude`.

## Code tour

```
com/idtech/
  BaseMod.java                  the mod's entry point; runs everything below at startup
  PackageManager.java           finds every class in a package (powers auto-registration)
  JSONManager.java              writes model and blockstate JSON for Quick items and blocks
  LanguageLocalization.java     rebuilds en_US.lang on every launch
  SoundHelper.java              the Speaker's list of 493 sounds
  item/
    QuickItem.java              the template's simple-item base class and helpers
    ItemMod.java                registers the Gel tools, armour, Thor's Hammer, Fire Sword,
                                Blapple and Mug, their materials and most recipes
    ItemGelIngot.java           Gel Ingot
    ItemGelSword.java           Gel Sword
    ItemGelPickaxe.java         Gel Pickaxe
    ItemCustumArmor.java        all four Gel armour pieces and the Strength VI effect
    ItemLightningHammer.java    Thor's Hammer
    ItemFireSword.java          Fire Sword
    ItemDeliciousFood.java      Blapple
    ItemMug.java                The Sacred Mug
    ItemStructureGel.java       Ketchup
    ItemTeleportRod.java        Teleporter
    ItemSpeaker.java            Speaker
    ItemSqueakyBall.java        Mr. Squeakers
  block/
    QuickBlock.java             the template's simple-block base class and helpers
    BlockBuilding.java          Gel Ore
    HotCoals.java               Hot Coals
    BlockBreadDeposit.java      Bread Deposit
    BlockRubber.java            Trampoline Block
    Mold.java                   Mold
    BlockMod.java               empty
  recipe/
    RecipeMod.java              the rest of the recipes, including the broken ones
  world/
    WorldMod.java               the unused biome helper
  proxy/
    ClientProxy.java            tells the game which model each item uses
    CommonProxy.java            the server-side stand-in, which does nothing
```

## Assets

Everything is in `src/main/resources/assets/examplemod/`:

| | Files |
|---|---|
| Item textures | 19 |
| Block textures | 12 |
| Worn armour textures | 2 |
| Item models | 43 |
| Block models | 11 |
| Blockstates | 13 |
| Language files | 3 (`en_US.lang`, `en_US_custom.lang`, and the template's `en_US.lang.orig`) |

Many of the models are leftovers from the renames above. Nine of them point at textures or parent models that don't exist, but none of those nine belong to an item that's actually in the game.
