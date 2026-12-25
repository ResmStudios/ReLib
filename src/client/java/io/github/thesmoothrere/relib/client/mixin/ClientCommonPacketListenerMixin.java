package io.github.thesmoothrere.relib.client.mixin;

import io.github.thesmoothrere.relib.client.command.ClientCommandRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class ClientCommonPacketListenerMixin {
    @Shadow
    protected SuggestionBox commandSuggestions;

    @Inject(method = "handleCommands", at = @At("RETURN"))
    private void relib$mergeClientCommands(ClientboundCommandsPacket packet, CallbackInfo ci) {
        ClientCommandRegistry.mergeCommandsIntoVanilla(this.commandSuggestions);
    }
}
