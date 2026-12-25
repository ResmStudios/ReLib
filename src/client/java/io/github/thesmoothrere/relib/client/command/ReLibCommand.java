package io.github.thesmoothrere.relib.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.github.thesmoothrere.relib.api.ConfigApi;
import io.github.thesmoothrere.relib.config.ConfigManager;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;

import java.util.Optional;

public class ReLibCommand {
    public void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                LiteralArgumentBuilder.<CommandSourceStack>literal("relib").then(
                        LiteralArgumentBuilder.<CommandSourceStack>literal("reload")
                                .executes(this::reloadAllConfigs)
                                .then(RequiredArgumentBuilder.<CommandSourceStack, String>argument("config", StringArgumentType.string())
                                        .suggests((ctx, cb) -> SuggestionContext.suggest(ConfigManager.getRegisteredConfigNames(), cb))
                                        .executes(this::reloadSingleConfig)
                                )
                )
        );
    }

    private int reloadAllConfigs(CommandContext<CommandSourceStack> context) {
        ConfigManager.reloadAll();
        sendFeedback("All configurations reloaded successfully!");
        return 1;
    }

    private int reloadSingleConfig(CommandContext<CommandSourceStack> context) {
        String targetName = StringArgumentType.getString(context, "config");
        Optional<ConfigApi> configOpt = ConfigManager.getByName(targetName);

        if (configOpt.isPresent()) {
            ConfigManager.reloadConfig(configOpt.get());
            sendFeedback("Config '" + targetName + "' reloaded successfully!");
        } else {
            sendError("No configuration found with name: " + targetName);
        }
        return 1;
    }

    private static void sendFeedback(String text) {
        Minecraft client = Minecraft.getInstance();
        if (client.player != null) {
            client.player.sendSystemMessage(
                    Component.literal(text).withStyle(ChatFormatting.GREEN)
            );
        }
    }

    private static void sendError(String text) {
        Minecraft client = Minecraft.getInstance();
        if (client.player != null) {
            client.player.sendSystemMessage(
                    Component.literal(text).withStyle(ChatFormatting.RED)
            );
        }
    }
}
