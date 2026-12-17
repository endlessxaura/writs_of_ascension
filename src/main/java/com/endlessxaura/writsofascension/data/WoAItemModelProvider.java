package com.endlessxaura.writsofascension.data;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.writsofascension.WritsOfAscension;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredItem;

@EventBusSubscriber(modid = WritsOfAscension.MOD_ID)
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

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        event.getGenerator().addProvider(
            event.includeServer(),
            new WoAItemModelProvider(
                event.getGenerator().getPackOutput(), 
                WritsOfAscension.MOD_ID, 
                event.getExistingFileHelper()
            )
        );
    }
}
