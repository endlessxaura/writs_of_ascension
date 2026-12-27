package com.endlessxaura.writsofascension;

import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;

import com.endlessxaura.writsofascension.data.WoABlockTagProvider;
import com.endlessxaura.writsofascension.data.WoAItemModelProvider;
import com.endlessxaura.writsofascension.data.WoALanguageProvider;
import com.endlessxaura.writsofascension.data.WoAMapDataProvider;
import com.endlessxaura.writsofascension.data.WoARecipeProvider;
import com.endlessxaura.writsofascension.data.WoAItemTagProvider;
import com.endlessxaura.writsofascension.items.MiscItems;
import com.endlessxaura.writsofascension.items.Writ;
import com.endlessxaura.writsofascension.items.Writs;
import com.endlessxaura.writsofascension.mobeffects.WoAMobEffects;
import com.mojang.logging.LogUtils;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.CreativeModeTabs;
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
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, MOD_ID);
    public static final Logger LOGGER = LogUtils.getLogger();

    public WritsOfAscension(IEventBus modEventBus, ModContainer modContainer) {
        WoAMobEffects.load(MOB_EFFECTS);
        Writs.load(ITEMS);
        MiscItems.load(ITEMS);
        MOB_EFFECTS.register(modEventBus);
        ITEMS.register(modEventBus);
    }

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for (DeferredItem<Writ> writ : Writs.All) {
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
        var blockTagProvider = new WoABlockTagProvider(packOutput, lookupProvider, MOD_ID, existingFileHelper);

        DataProvider[] providers = new DataProvider[] {
            new WoALanguageProvider(packOutput, MOD_ID, "en_us"),
            new WoAMapDataProvider(packOutput, lookupProvider),
            new WoAItemModelProvider(packOutput, MOD_ID, existingFileHelper),
            new WoARecipeProvider(packOutput, lookupProvider),
            blockTagProvider,
            new WoAItemTagProvider(packOutput, lookupProvider, blockTagProvider.contentsGetter(), MOD_ID, existingFileHelper)
        };

        for (DataProvider provider : providers) {
            generator.addProvider(event.includeServer(), provider);
        }
    }
}
