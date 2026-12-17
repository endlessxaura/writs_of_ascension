package com.endlessxaura.writsofascension.data;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.writsofascension.WritsOfAscension;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

@EventBusSubscriber(modid = WritsOfAscension.MOD_ID)
public class WoAMapDataProvider extends DataMapProvider  {
    private static final int BURN_TIME = 100;

    public WoAMapDataProvider(PackOutput packOutput, CompletableFuture<Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(Provider provider) {
        for (DeferredItem<Item> writ : Writs.AllWrits) {
            this.builder(NeoForgeDataMaps.FURNACE_FUELS).add(
                writ.getId(), 
                new FurnaceFuel(BURN_TIME), 
                true
            );
        }
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        event.getGenerator().addProvider(
            event.includeServer(),
            new WoAMapDataProvider(
                event.getGenerator().getPackOutput(), 
                event.getLookupProvider()
            )
        );
    }
}
