package com.endlessxaura.writsofascension.data;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.writsofascension.items.MiscItems;
import com.endlessxaura.writsofascension.items.Writ;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;

public class WoARecipeProvider extends RecipeProvider {

    public WoARecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
        super(output, registries);
    }

    private void buildWrit(RecipeOutput output, DeferredItem<Writ> writ, Item material) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, writ)
            .requires(Items.STICK)
            .requires(Items.PAPER)
            .requires(material)
            .unlockedBy("has_stick", has(Items.STICK))
            .unlockedBy("has_paper", has(Items.PAPER))
            .unlockedBy("has_" + material.toString().split(":")[1], has(material))
            .save(output);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        buildWrit(output, Writs.WritOfApprenticeship, Items.CHARCOAL);
        buildWrit(output, Writs.WritOfAscension, Items.LAPIS_LAZULI);
        buildWrit(output, Writs.WritOfInvention, Items.REDSTONE);
        buildWrit(output, Writs.WritOfPerdition, Items.BLAZE_POWDER);
        buildWrit(output, Writs.WritOfDivinity, Items.GLOWSTONE_DUST);
        buildWrit(output, Writs.WritOfEnder, Items.ENDER_PEARL);
        buildWrit(output, Writs.WritOfUnreality, Items.CHORUS_FRUIT);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, MiscItems.DraughtOfOblivion)
            .requires(Items.WATER_BUCKET)
            .requires(Items.FERMENTED_SPIDER_EYE)
            .requires(Items.WHEAT)
            .requires(Items.ROTTEN_FLESH)
            .unlockedBy("has_bucket", has(Items.WATER_BUCKET))
            .unlockedBy("has_fermented_spider_eye", has(Items.FERMENTED_SPIDER_EYE))
            .unlockedBy("has_wheat", has(Items.WHEAT))
            .unlockedBy("has_rotten_flesh", has(Items.ROTTEN_FLESH))
            .save(output);
    }
}
