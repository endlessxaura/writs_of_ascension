package com.endlessxaura.writsofascension.data;

import com.endlessxaura.writsofascension.WritsOfAscension;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredItem;

@EventBusSubscriber(modid = WritsOfAscension.MOD_ID)
public class WoALanguageProvider extends LanguageProvider {

    public WoALanguageProvider(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        for (DeferredItem<Item> writ : Writs.AllWrits) {
            add(writ.get(), "Writ of Apprenticeship");
        }
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        event.getGenerator().addProvider(
            event.includeServer(),
            new WoALanguageProvider(
                event.getGenerator().getPackOutput(), 
                WritsOfAscension.MOD_ID, 
                "en_us"
            )
        );
    }
}
