package com.endlessxaura.writsofascension.items;

import java.util.List;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Writs {
    public static DeferredItem<Item> WritOfApprenticeship;

    public static List<DeferredItem<Item>> AllWrits; 

    /*
        Loads all of the writs into the item registry
        @param registry: The registry to load the writs into
    */
    public static void loadWrits(DeferredRegister.Items registry) {
        WritOfApprenticeship = registry.registerSimpleItem(
            "writ_of_apprenticeship", 
            new Item.Properties().rarity(Rarity.COMMON)
        );
        AllWrits = List.of(WritOfApprenticeship);
    }
}
