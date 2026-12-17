package com.endlessxaura.writsofascension.data;

import com.endlessxaura.writsofascension.WritsOfAscension;
import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = WritsOfAscension.MOD_ID)
public class WoALanguageProvider extends LanguageProvider {

    public WoALanguageProvider(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        add(Writs.WritOfApprenticeship.get(), "Writ of Apprenticeship");
        add(Writs.WritOfAscension.get(), "Writ of Ascension");
        add(Writs.WritOfInvention.get(), "Writ of Invention");
        add(Writs.WritOfPerdition.get(), "Writ of Perdition");
        add(Writs.WritOfDivinity.get(), "Writ of Divinity");
        add(Writs.WritOfEnder.get(), "Writ of Ender");
        add(Writs.WritOfUnreality.get(), "Writ of Unreality");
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
