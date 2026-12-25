package com.endlessxaura.writsofascension.data;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.writsofascension.items.Writ;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

public class WoAMapDataProvider extends DataMapProvider  {
    private static final int BURN_TIME = 100;

    public WoAMapDataProvider(PackOutput packOutput, CompletableFuture<Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(Provider provider) {
        for (DeferredItem<Writ> writ : Writs.All) {
            this.builder(NeoForgeDataMaps.FURNACE_FUELS).add(
                writ.getId(), 
                new FurnaceFuel(BURN_TIME), 
                true
            );
        }
    }
}
