# DMZ Delight (Farmer's Delight addon for DragonMine Z)

Minecraft 1.20.1 / Forge 47.x / Java 17.

## Build (needs internet for Gradle to fetch Forge)
    gradle wrapper --gradle-version 8.8   # once, if you have no wrapper
    ./gradlew build                        # jar lands in build/libs/
Dev client: ./gradlew runClient (put farmersdelight, dragonminez, GeckoLib,
TerraBlender and Curios jars in run/mods/).

## Items
Cooking Pot: Dinosaur Meat Stew, Capsule Corp Ramen, Chi-Chi's Dumplings, Namekian Tea.
Crafting table: Majin Candy.

Textures are placeholders: replace the PNGs in assets/dmzdelight/textures/item/.

## Dinosaur Meat Stew
The stew uses the item tag data/dmzdelight/tags/items/raw_dinosaur_meat.json, which
contains only dragonminez:raw_dino_meat (adult raw dino meat). The baby meat
(dragonminez:raw_baby_dino_meat) is deliberately NOT in the tag, so it is rejected.
The id was inferred from DragonMineZ wiki image names; confirm in-game with F3+H.
