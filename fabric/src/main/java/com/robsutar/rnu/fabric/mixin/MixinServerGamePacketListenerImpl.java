package com.robsutar.rnu.fabric.mixin;

import com.robsutar.rnu.InitializeHook;
import com.robsutar.rnu.ResourcePackNoUpload;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerCommonPacketListenerImpl.class)
public abstract class MixinServerGamePacketListenerImpl {
    @Inject(method = "handleResourcePackResponse", at = @At("HEAD"))
    private void onHandleResourcePackResponse(ServerboundResourcePackPacket packet, CallbackInfo ci) {
        if (!((Object) this instanceof ServerGamePacketListenerImpl handler)) return;

        ResourcePackNoUpload rnu = InitializeHook.instance().rnu();
        if (rnu == null || rnu.listener() == null) return;

        rnu.listener().onPlayerResourcePackStatus(handler.player, packet.action());
    }
}
