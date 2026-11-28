package me.uxokpro1234.uxushud.mixin;

import me.uxokpro1234.uxushud.utils.TPSHud;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class MixinNetworkPlayHandler {
    // Yarn onWorldTimeUpdate == Mojang handleSetTime; packet.time() == gameTime()
    @Inject(method = "handleSetTime", at = @At("HEAD"))
    private void onSetTime(ClientboundSetTimePacket packet, CallbackInfo ci) {
        TPSHud.updateTime(packet.gameTime());
    }
}
