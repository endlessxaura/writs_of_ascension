package com.endlessxaura.writsofascension.data;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.writsofascension.items.Writ;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class WoAItemTagProvider extends ItemTagsProvider {

    public WoAItemTagProvider(
        PackOutput output,
        CompletableFuture<HolderLookup.Provider> lookupProvider,
        CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
        String modId,
        ExistingFileHelper existingFileHelper
    ) {
        super(output, lookupProvider, blockTags, modId, existingFileHelper);
    }

    @Override
    protected void addTags(Provider provider) {
        var tagBuilder = tag(Writs.Tag).replace();
        for (DeferredItem<Writ> writ : Writs.All) {
            tagBuilder.add(writ.getKey());
        }
    }
    
}
