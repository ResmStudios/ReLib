package io.github.thesmoothrere.relib.client.mixin;

import io.github.thesmoothrere.relib.client.command.ClientCommandRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientSuggestionContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMxin {
    @Shadow
    @Final
    private ClientSuggestionContext suggestionsProvider;

    @Inject(
            method = "sendCommand",
            at = @At("HEAD"),
            cancellable = true
    )
    private void handleClientSideCommand(String command, CallbackInfo ci) {
        if (ClientCommandRegistry.executeClientCommand(command, this.suggestionsProvider)) {
            ci.cancel();
        }
    }

    @Inject(method = "sendUnattendedCommand", at = @At("HEAD"), cancellable = true)
    private void onSendCommand(String command, Screen screenAfterCommand, CallbackInfo ci) {
        if (ClientCommandRegistry.executeClientCommand(command, this.suggestionsProvider)) {
            ci.cancel();
        }
    }
}
