package com.endlessxaura.writsofascension.items;

import com.endlessxaura.writsofascension.mobeffects.WoAMobEffects;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MiscItems {
    public static DeferredItem<Item> DraughtOfOblivion;
    
    /*
        Loads all of the potions into the item registry
        @param registry: The registry to load the writs into
    */
    public static void load(DeferredRegister.Items registry) {
        DraughtOfOblivion = registry.registerSimpleItem(
            "draught_of_oblivion",
            new Item.Properties().food(
                new FoodProperties.Builder()
                    .usingConvertsTo(Items.BUCKET)
                    .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200), 100)
                    .effect(() -> new MobEffectInstance(WoAMobEffects.SkillForgetting, 0, 0, false, false, false), 100)
                    .build()
            )
        );
    }
}
