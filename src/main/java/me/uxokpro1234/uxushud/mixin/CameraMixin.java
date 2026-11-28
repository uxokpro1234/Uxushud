package me.uxokpro1234.uxushud.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static me.uxokpro1234.uxushud.UxusHud.spectatorcameraclip;

@Mixin(Camera.class)
public abstract class CameraMixin {
    // Yarn Camera#clipToSpace == Mojang Camera#getMaxZoom
    @Inject(method = "getMaxZoom", at = @At("HEAD"), cancellable = true)
    private void onGetMaxZoom(float desiredCameraDistance, CallbackInfoReturnable<Float> cir) {
        Minecraft client = Minecraft.getInstance();
        if (spectatorcameraclip && client.player != null && client.player.isSpectator()) {
            cir.setReturnValue(desiredCameraDistance);
        }
    }
}
