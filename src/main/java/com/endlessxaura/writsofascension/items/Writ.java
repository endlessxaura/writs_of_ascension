package com.endlessxaura.writsofascension.items;

import com.endlessxaura.writsofascension.WritsOfAscension;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.puffish.skillsmod.SkillsMod;
import net.puffish.skillsmod.api.Category;
import net.puffish.skillsmod.api.SkillsAPI;

public class Writ extends Item {

    public Writ(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        WritsOfAscension.LOGGER.info("fooey");
        return super.use(level, player, usedHand);
    }
    
    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity interactionTarget, InteractionHand usedHand) {
        String targetId = BuiltInRegistries.ENTITY_TYPE
            .getKey(interactionTarget.getType())
            .toString();
        WritsOfAscension.LOGGER.info("writ interacted with " + targetId);
        if (!player.level().isClientSide && player instanceof ServerPlayer) {
            WritsOfAscension.LOGGER.info("Got a server player");
            if (targetId.equals("minecraft:villager")) {
                ResourceLocation categoryId = ResourceLocation.parse("prestigious_professions:warrior");
                Category category = SkillsAPI.getCategory(categoryId).orElseThrow();
                category.unlock((ServerPlayer)player);
                return InteractionResult.CONSUME;
            } else {
                return super.interactLivingEntity(stack, player, interactionTarget, usedHand);
            }
        } else {
            WritsOfAscension.LOGGER.info("Called client side");
            return InteractionResult.sidedSuccess(player.level().isClientSide);
        }
    }
}
