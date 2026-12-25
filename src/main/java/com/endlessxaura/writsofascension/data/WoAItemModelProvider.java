package com.endlessxaura.writsofascension.data;

import com.endlessxaura.writsofascension.items.MiscItems;
import com.endlessxaura.writsofascension.items.Writ;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class WoAItemModelProvider extends ItemModelProvider {
    public WoAItemModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (DeferredItem<Writ> writ : Writs.All) {
            basicItem(writ.getId());
        }
        basicItem(MiscItems.DraughtOfOblivion.getId());
    }
}
