package com.endlessxaura.writsofascension.data;

import com.endlessxaura.writsofascension.WritsOfAscension;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredItem;

public class WoAItemModelProvider extends ItemModelProvider {
    public WoAItemModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (DeferredItem<Item> writ : Writs.AllWrits) {
            basicItem(writ.getId());
        }
    }
}
