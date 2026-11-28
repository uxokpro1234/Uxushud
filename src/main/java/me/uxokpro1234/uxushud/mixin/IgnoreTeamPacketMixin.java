package me.uxokpro1234.uxushud.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class IgnoreTeamPacketMixin {

    // Yarn onTeam == Mojang handleSetPlayerTeamPacket
    @Inject(method = "handleSetPlayerTeamPacket", at = @At("HEAD"), cancellable = true)
    private void ignoreTeamPacket(ClientboundSetPlayerTeamPacket packet, CallbackInfo ci) {
        ci.cancel();
    }
}
