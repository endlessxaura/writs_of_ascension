package com.endlessxaura.writsofascension;

import com.endlessxaura.writsofascension.items.Writs;   // This will give a warning, but it

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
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
        modEventBus.addListener(this::commonSetup);
        Writs.loadWrits(ITEMS);
        ITEMS.register(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
    }

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for (DeferredItem<Item> writ : Writs.AllWrits) {
                event.accept(writ.get());
            }
        }
    }
}
