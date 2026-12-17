# Writs of Ascension

This Minecraft mod adds craftable writs that unlock categories within Pufferfish's Skills. This allows you to create custom classes that are triggered by interaction with the world. The writs are very customizable to work within your Minecraft modpack's themes and world.

## Items

There are six writs and a consumable within this mod. You don't need to use them all and they can be enabled or disabled from the config. All writs are crafted with paper, a stick and one other ingredient, depending on the writ.

### The Writ of Apprenticeship

This writ is the simplest of them, requiring just charcoal. The writ of apprenticeship is intended to be used on a mob to activate its effects, but it can be used on any target or none at all if configured appropriately.

### The Writ of Ascension

This writ is for mastery, requiring lapis lazuli. The writ of ascension is a separate item meant to lock skill trees further into the progression of Minecraft.

### The Writ of Infernus

This writ is for nether-bound skill trees, requiring a blaze rod. The writ of infernus necessarily limits the skill tree to post-nether progression.

### The Writ of Divinity

This writ is for nether-bound skill trees without the occult/evil flare, requiring glowstone dust. The writ of divinity, like the writ of infernus, makes the skill tree later in progression, although some naturally generating structures will contain glowstone as a short-cut.

### The Writ of Ender

This writ is harder to obtain, but still possible within the overworld. It requires an end pearl. Particularly skills players might obtain it early.

### The Writ of the Cosmos

This writ is for the arcane heights of power, requiring paper and an end rod. This writ is meant to be used at endgame, to lock out the  most powerful abilities.

### The Draught of Oblivion

This consumable is crafted at a brewing station by using wheat on a potion of poison base. When consumed, it gives naseau for 10 seconds and removes all unlocked skill trees. It does not refund the experience by default.

## Skill Trees

This mod does not include skill trees. Those must come from outside of this mod. However, it does include some configurations that interact with those skill trees. It searches a new file in each category called `writs.json`. This file appears as follows:

```
{
    "writs": [
        {
            "writ": "The item ID of the writ that needs to be used",
            "target": "The target that it needs to be used on. Can be blank if not target is required.",
            "nbt_data": "Required NBT data for the target",
            "requirements": [
                {
                    "category": "The category name that is required to unlock this one",
                    "condition": "Accepts 'and' or 'or'. Whether this class is required in addition to or instead of the others."
                }
            ],
            "excludes": [
                "A list of categories that this category is exclusive with"
            ]
        }
    ]
}
```

Because of the above structure, it's possible for a category to allow more than one writ to unlock it, and for each writ to have distinct requirements and exclusions. This is simply to make the mod as flexible as possible. Most mods will only allow one writ to work. This example would require a writ of apprenticeship to be used on a villager with the farmer profession while you are already a novice. It would exclude the blacksmith.

```
{
    "writs": [
        {
            "writ": "writs_of_ascension.writ_of_apprenticeship",
            "target": "minecraft:villager",
            "nbt_data": "{VillagerData:{Profession:farmer}}",
            "requirements": [
                {
                    "category": "novice",
                    "condition": "and"
                }
            ],
            "excludes": [
                "blacksmith"
            ]
        }
    ]
}
```