package com.endlessxaura.writsofascension.mobeffects;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

public class WoAMobEffects {
    public static Holder<MobEffect> SkillForgetting;
    
    /*
        Loads all of the effects into the mob effect registry
        @param registry: The registry to load the writs into
    */
    public static void load(DeferredRegister<MobEffect> registry) {
        SkillForgetting = registry.register(
            "skill_forgetting", 
            () -> new SkillForgetting(MobEffectCategory.HARMFUL, 0x9B6CCC)
        );
    }
}