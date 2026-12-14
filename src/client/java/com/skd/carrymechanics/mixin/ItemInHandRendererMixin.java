package com.skd.carrymechanics.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.carrymechanics.carry.CarryDataManager;
import com.skd.carrymechanics.client.compat.FirstPersonCompat;
import com.skd.carrymechanics.client.render.CarriedObjectRender;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public class ItemInHandRendererMixin {

    @Inject(method = "renderHandsWithItems", at = @At("HEAD"), cancellable = true, require = 0)
    private void onRenderHandsWithItems(float partialTick, PoseStack poseStack, net.minecraft.client.renderer.MultiBufferSource.BufferSource buffer, LocalPlayer player, int light, CallbackInfo ci) {
        if (CarryDataManager.getCarryData(player).isCarrying()) {
            if (!FirstPersonCompat.isActive()) {
                CarriedObjectRender.draw(player, poseStack, light, buffer, true);
            }
            ci.cancel();
        }
    }
}
