package io.github.thesmoothrere.relib.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.chat.Component;

public class ReLibCommand {
    public void register(CommandDispatcher<ClientSuggestionProvider> dispatcher) {
        dispatcher.register(
                LiteralArgumentBuilder.<ClientSuggestionProvider>literal("relib")
                        .executes(context -> {
                            Minecraft instance = Minecraft.getInstance();
                            if (instance.player != null) {
                                instance.player.sendSystemMessage(Component.literal("Hello from relib command"));
                            }
                            return 1;
                        })
        );
    }
}
