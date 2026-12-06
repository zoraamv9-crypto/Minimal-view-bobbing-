package com.example.minimalbob.mixins;

import com.example.minimalbob.MinimalViewBobbing;
import net.minecraft.client.renderer.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityRenderer.class)
public abstract class MixinEntityRenderer {

    @Shadow
    private void setupViewBobbing(float partialTicks) {
    }

    /**
     * setupCameraTransform is the only place the world camera gets bobbed.
     * renderHand calls setupViewBobbing separately, so redirecting here
     * leaves the held-item bobbing untouched.
     */
    @Redirect(
        method = "setupCameraTransform",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/EntityRenderer;setupViewBobbing(F)V"
        )
    )
    private void minimalbob$cameraBobbing(EntityRenderer instance, float partialTicks) {
        if (!MinimalViewBobbing.enabled) {
            this.setupViewBobbing(partialTicks);
        }
    }
}
