package me.uxokpro1234.uxushud.mixin;

import me.uxokpro1234.uxushud.utils.HudTexts;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static me.uxokpro1234.uxushud.UxusHud.*;

@Mixin(Gui.class)
public abstract class InGameHudMixin {
    // Yarn InGameHud#render == Mojang (26.1) Gui#extractRenderState
    @Inject(method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V", at = @At("TAIL"))
    private void uxushud$render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        Font font = mc.font;

        if (fps) graphics.text(font, HudTexts.fps(), fpsx, fpsy, color, true);
        if (ping) graphics.text(font, HudTexts.ping(), pingx, pingy, color, true);
        if (tps) graphics.text(font, HudTexts.tps(), tpsx, tpsy, color, true);

        if (sprinthud && mc.options.keySprint.isDown()) {
            int y = mc.screen instanceof ChatScreen ? sprinthudy - 17 : sprinthudy;
            graphics.text(font, HudTexts.SPRINT, sprinthudx, y, color, true);
        }

        if (saturationhud) {
            int sat = Mth.ceil(mc.player.getFoodData().getSaturationLevel());
            float hue = Mth.clamp(sat / 20.0f, 0.0f, 1.0f);
            int rgb = java.awt.Color.HSBtoRGB(hue / 3.0f, 0.8f, 1.0f) | 0xFF000000;
            graphics.text(font, String.valueOf(sat), graphics.guiWidth() / 2 + 94, graphics.guiHeight() - 39, rgb, true);
        }
    }
}
