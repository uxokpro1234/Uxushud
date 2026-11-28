package me.uxokpro1234.uxushud.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static me.uxokpro1234.uxushud.UxusHud.pothud;
import static me.uxokpro1234.uxushud.UxusHud.pothudy;

@Mixin(Gui.class)
public abstract class PotionHudMixin {
    // Yarn renderStatusEffectOverlay == Mojang (26.1) Gui#extractEffects
    @Inject(method = "extractEffects", at = @At("HEAD"), cancellable = true)
    private void uxushud$effects(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (!pothud) return;          // off -> vanilla overlay
        ci.cancel();

        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;

        List<MobEffectInstance> effects = new ArrayList<>(client.player.getActiveEffects());
        if (effects.isEmpty()) return;
        effects.sort(Collections.reverseOrder());

        Font font = client.font;
        int i = 0;
        for (MobEffectInstance effect : effects) {
            int x = 3;
            int y = 18 * i + pothudy;
            i++;

            Identifier effectId = BuiltInRegistries.MOB_EFFECT.getKey(effect.getEffect().value());
            if (effectId != null) {
                Identifier icon = effectId.withPrefix("mob_effect/");
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, icon, x, y, 18, 18);
            }

            int duration = effect.getDuration() / 20;
            long mins = TimeUnit.SECONDS.toMinutes(duration);
            long secs = duration - TimeUnit.MINUTES.toSeconds(mins);

            String text;
            if (effect.isInfiniteDuration()) text = "\u221E";
            else if (mins == 0) text = secs + " sec";
            else text = String.format("%d min, %d sec", mins, secs);

            int c = duration <= 5 ? 0xFFFF5555 : duration <= 15 ? 0xFFFFAA00 : duration <= 25 ? 0xFFFFFF55 : 0xFFFFFFFF;

            graphics.text(font, text, x + 21, y + 5, c, true);
        }
    }
}
