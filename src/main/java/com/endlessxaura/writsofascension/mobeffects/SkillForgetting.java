package com.endlessxaura.writsofascension.mobeffects;

import com.endlessxaura.writsofascension.WritsOfAscension;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.puffish.skillsmod.SkillsMod;
import net.puffish.skillsmod.api.SkillsAPI;
import net.puffish.skillsmod.util.CategoryFilter;

public class SkillForgetting extends InstantenousMobEffect {

    public SkillForgetting(MobEffectCategory category, int color) {
        super(category, color);
    }
    
    @Override
    public void onEffectAdded(LivingEntity livingEntity, int amplifier) {
        super.onEffectAdded(livingEntity, amplifier);
        WritsOfAscension.LOGGER.info("here");
        if (livingEntity instanceof ServerPlayer) {
            WritsOfAscension.LOGGER.info("server player found");
            for (var categoryId : SkillsMod.getInstance().getCategories(CategoryFilter.ALL)) {
                WritsOfAscension.LOGGER.info(categoryId.toString());
                var category = SkillsAPI.getCategory(categoryId).orElseThrow();
                category.lock((ServerPlayer)livingEntity);
            }
        }
    }
}
