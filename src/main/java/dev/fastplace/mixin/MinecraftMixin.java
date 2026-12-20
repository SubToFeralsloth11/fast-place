package dev.fastplace.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Holding use with a block in either hand places a block every tick (vanilla waits 4 ticks between uses). */
@Mixin(Minecraft.class)
abstract class MinecraftMixin {
    @Shadow private int rightClickDelay;
    @Shadow public LocalPlayer player;

    @Inject(method = "startUseItem", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;rightClickDelay:I", opcode = Opcodes.PUTFIELD, shift = At.Shift.AFTER))
    private void fastplace$noDelayForBlocks(CallbackInfo ci) {
        if (player != null && (player.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof BlockItem
                || player.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof BlockItem)) {
            rightClickDelay = 0;
        }
    }
}
