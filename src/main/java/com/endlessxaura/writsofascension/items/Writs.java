package com.endlessxaura.writsofascension.items;

import java.util.List;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Writs {
    public static DeferredItem<Item> WritOfApprenticeship;
    public static DeferredItem<Item> WritOfAscension;
    public static DeferredItem<Item> WritOfInvention;
    public static DeferredItem<Item> WritOfPerdition;
    public static DeferredItem<Item> WritOfDivinity;
    public static DeferredItem<Item> WritOfEnder;
    public static DeferredItem<Item> WritOfUnreality;

    public static List<DeferredItem<Item>> AllWrits; 

    /*
        Loads all of the writs into the item registry
        @param registry: The registry to load the writs into
    */
    public static void loadWrits(DeferredRegister.Items registry) {
        WritOfApprenticeship = registry.registerSimpleItem("writ_of_apprenticeship");
        WritOfAscension = registry.registerSimpleItem("writ_of_ascension");
        WritOfInvention = registry.registerSimpleItem("writ_of_invention");
        WritOfPerdition = registry.registerSimpleItem("writ_of_perdition");
        WritOfDivinity = registry.registerSimpleItem("writ_of_divinity");
        WritOfEnder = registry.registerSimpleItem("writ_of_ender");
        WritOfUnreality = registry.registerSimpleItem("writ_of_unreality");
        AllWrits = List.of(
            WritOfApprenticeship,
            WritOfAscension,
            WritOfInvention,
            WritOfPerdition,
            WritOfDivinity,
            WritOfEnder,
            WritOfUnreality
        );
    }
}
