package com.endlessxaura.writsofascension;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.writsofascension.data.WoAItemModelProvider;
import com.endlessxaura.writsofascension.data.WoALanguageProvider;
import com.endlessxaura.writsofascension.data.WoAMapDataProvider;
import com.endlessxaura.writsofascension.data.WoARecipeProvider;
import com.endlessxaura.writsofascension.items.MiscItems;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(WritsOfAscension.MOD_ID)
@EventBusSubscriber(modid = WritsOfAscension.MOD_ID)
public class WritsOfAscension {
    public static final String MOD_ID = "writs_of_ascension";
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);

    public WritsOfAscension(IEventBus modEventBus, ModContainer modContainer) {
        Writs.load(ITEMS);
        MiscItems.load(ITEMS);
        ITEMS.register(modEventBus);
    }

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for (DeferredItem<Item> writ : Writs.AllWrits) {
                event.accept(writ.get());
            }
        }
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(MiscItems.DraughtOfOblivion);
        }
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        DataProvider[] providers = new DataProvider[] {
            new WoALanguageProvider(packOutput, MOD_ID, "en_us"),
            new WoAMapDataProvider(packOutput, lookupProvider),
            new WoAItemModelProvider(packOutput, MOD_ID, existingFileHelper),
            new WoARecipeProvider(packOutput, lookupProvider)
        };

        for (DataProvider provider : providers) {
            generator.addProvider(event.includeServer(), provider);
        }
    }
}
