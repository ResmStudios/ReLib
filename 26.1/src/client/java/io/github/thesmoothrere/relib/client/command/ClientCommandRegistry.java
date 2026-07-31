package io.github.thesmoothrere.relib.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.exceptions.BuiltInExceptionProvider;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.CommandNode;
import io.github.thesmoothrere.relib.Constants;
import io.github.thesmoothrere.relib.client.mixin.ClientSuggestionProviderAccessor;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

import java.util.HashMap;
import java.util.Map;

public class ClientCommandRegistry {
    public static final CommandDispatcher<ClientSuggestionProvider> DISPATCHER = new CommandDispatcher<>();

    public static void init() {
        new ReLibCommand().register(DISPATCHER);
    }

    /**
     * Tries to execute a client command.
     * Returns true if handled locally, false if it should fall back to the server.
     */
    public static boolean executeClientCommand(String command, ClientSuggestionProvider source) {
        try {
            DISPATCHER.execute(command, source);
            return true; // Command executed cleanly! Cancel server packet.
        } catch (CommandSyntaxException e) {
            BuiltInExceptionProvider builtins = CommandSyntaxException.BUILT_IN_EXCEPTIONS;

            // If Brigadier says "I don't know what this command is", it's a server command!
            if (e.getType() == builtins.dispatcherUnknownCommand() || e.getType() == builtins.dispatcherParseException()) {
                return false; // Fallback: Send to server
            }

            // The command IS a client command, but the user typed wrong arguments!
            // Print the red syntax error directly to their chat screen.
            Minecraft client = ((ClientSuggestionProviderAccessor) source).getMinecraft();
            if (client.player != null) {
                client.player.sendSystemMessage(Component.literal(e.getMessage()).withStyle(ChatFormatting.RED));
            }
            return true; // Handled locally, cancel sending broken command to server.
        } catch (Exception e) {
            Constants.LOGGER.error("Error while executing client command: {}", e.getMessage());
            return true;
        }
    }

    public static void mergeCommandsIntoVanilla(CommandDispatcher<SharedSuggestionProvider> target, ClientSuggestionProvider source) {
        Map<CommandNode<ClientSuggestionProvider>, CommandNode<SharedSuggestionProvider>> nodes = new HashMap<>();

        // Map our root straight to vanilla's root target
        nodes.put(DISPATCHER.getRoot(), target.getRoot());

        // Deep copy children over safely
        copyChildren(DISPATCHER.getRoot(), target.getRoot(), source, nodes);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void copyChildren(
            CommandNode<ClientSuggestionProvider> root,
            CommandNode<SharedSuggestionProvider> newRoot,
            ClientSuggestionProvider source,
            Map<CommandNode<ClientSuggestionProvider>, CommandNode<SharedSuggestionProvider>> nodes
    ) {
        for (CommandNode<ClientSuggestionProvider> child : root.getChildren()) {
            if (!child.canUse(source)) continue;

            // Generate an argument builder matching vanilla's source type expectation
            ArgumentBuilder builder = child.createBuilder();

            // Strip out operational constraints, forcing them to always visible on client
            builder.requires(s -> true);

            // Stub out actual execution behavior so the client UI registers it as a valid executable command
            if (builder.getCommand() != null) {
                builder.executes(context -> 0);
            }

            // Route any node redirects cleanly
            if (builder.getRedirect() != null) {
                builder.redirect(nodes.get(builder.getRedirect()));
            }

            CommandNode<SharedSuggestionProvider> result = builder.build();
            nodes.put(child, result);
            newRoot.addChild(result);

            if (!child.getChildren().isEmpty()) {
                copyChildren(child, (CommandNode) result, source, nodes);
            }
        }
    }
}
