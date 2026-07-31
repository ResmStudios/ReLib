package io.github.thesmoothrere.relib.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Environment(EnvType.CLIENT)
@Mixin(ClientSuggestionProvider.class)
public interface ClientSuggestionProviderAccessor {
    @Accessor("minecraft")
    Minecraft getMinecraft();
}
