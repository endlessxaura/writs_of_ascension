# Writs of Ascension

This Minecraft mod adds craftable writs that unlock categories within Pufferfish's Skills. This allows you to create custom classes that are triggered by interaction with the world. The writs are very customizable to work within your Minecraft modpack's themes and world.

## Writs
There are six writs. You don't need to use them all and they can be enabled or disabled from the config. All writs are crafted with paper, a stick and one other ingredient, depending on the writ. The ingredient serves to lock the related skill category into a certain point of progression and may be used to theme certain modpacks. For example, the writ of invention may be more appropriate for a technical skill category than a writ of ascension.

| Writ Type      | Ingredient   |
| -------------- | ------------ | 
| Apprenticeship | Charcoal     |
| Ascension      | Lapis        |
| Invention      | Redstone     |
| Perdition      | Blaze Rod    |
| Divinity       | Glowstone    |
| Ender          | Ender Pearl  |
| Unreality      | Chorus Fruit |

## The Draught of Oblivion

This consumable is crafted with a bucket of water, wheat, fermented spider eye, and rotten flesh. When consumed, it gives naseau for 10 seconds and removes all unlocked skill categories from this mod. It does not refund the experience by default.

## Skill Trees

This mod does not include skill categories. Those must come from outside of this mod. However, it does include some configurations that interact with those skill categories. It searches a new file in each category called `writs.json`. This file appears as follows:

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