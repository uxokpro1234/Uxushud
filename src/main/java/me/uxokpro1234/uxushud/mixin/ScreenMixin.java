package me.uxokpro1234.uxushud.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static me.uxokpro1234.uxushud.UxusHud.noguibg;

@Mixin(value = Screen.class, priority = 500)
public abstract class ScreenMixin {

    // Yarn renderBackground == Mojang (26.1) extractBackground
    @Inject(method = "extractBackground", at = @At("HEAD"), cancellable = true)
    private void uxushud$noBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (noguibg) ci.cancel();
    }
}
