package com.endlessxaura.writsofascension.items;

import java.util.List;

import com.endlessxaura.writsofascension.WritsOfAscension;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Writs {
    
    public static DeferredItem<Writ> WritOfApprenticeship;
    public static DeferredItem<Writ> WritOfAscension;
    public static DeferredItem<Writ> WritOfInvention;
    public static DeferredItem<Writ> WritOfPerdition;
    public static DeferredItem<Writ> WritOfDivinity;
    public static DeferredItem<Writ> WritOfEnder;
    public static DeferredItem<Writ> WritOfUnreality;

    public static List<DeferredItem<Writ>> All; 
    public static TagKey<Item> Tag = TagKey.create(
        Registries.ITEM, 
        ResourceLocation.fromNamespaceAndPath(WritsOfAscension.MOD_ID, "writs")
    );

    /*
        Loads all of the writs into the item registry
        @param registry: The registry to load the writs into
    */
    public static void load(DeferredRegister.Items registry) {
        WritOfApprenticeship = registry.registerItem("writ_of_apprenticeship", p -> new Writ(p));
        WritOfAscension = registry.registerItem("writ_of_ascension", p -> new Writ(p));
        WritOfInvention = registry.registerItem("writ_of_invention", p -> new Writ(p));
        WritOfPerdition = registry.registerItem("writ_of_perdition", p -> new Writ(p));
        WritOfDivinity = registry.registerItem("writ_of_divinity", p -> new Writ(p));
        WritOfEnder = registry.registerItem("writ_of_ender", p -> new Writ(p));
        WritOfUnreality = registry.registerItem("writ_of_unreality", p -> new Writ(p));
        All = List.of(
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
