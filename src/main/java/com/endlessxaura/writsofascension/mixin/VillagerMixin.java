package com.endlessxaura.writsofascension.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.endlessxaura.writsofascension.items.Writs;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

@Mixin(Villager.class)
public class VillagerMixin {
    
    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void checkWrit(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack held = hand == InteractionHand.MAIN_HAND ? player.getMainHandItem() : player.getOffhandItem();
        if (held.is(Writs.Tag)) {
            if (!player.level().isClientSide) {
                cir.setReturnValue(InteractionResult.PASS);
            } else {
                cir.setReturnValue(InteractionResult.sidedSuccess(player.level().isClientSide));
            }
        }
    }
}
