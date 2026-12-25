package io.github.thesmoothrere.relib.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.exceptions.BuiltInExceptionProvider;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.CommandNode;
import io.github.thesmoothrere.relib.Constants;
import io.github.thesmoothrere.relib.client.mixin.CommandBoxAccessor;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;

import java.util.HashMap;
import java.util.Map;

public class ClientCommandRegistry {
    public static final CommandDispatcher<SuggestionContext> DISPATCHER = new CommandDispatcher<>();

    public static void init() {
        new ReLibCommand().register(DISPATCHER);
    }

    /**
     * Tries to execute a client command.
     * Returns true if handled locally, false if it should fall back to the server.
     */
    public static boolean executeClientCommand(String command, SuggestionContext source) {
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
            Minecraft client = Minecraft.getInstance();
            if (client.player != null) {
                client.player.sendSystemMessage(Component.literal(e.getMessage()).withStyle(ChatFormatting.RED));
            }
            return true; // Handled locally, cancel sending broken command to server.
        } catch (Exception e) {
            Constants.LOGGER.error("Error while executing client command: {}", e.getMessage());
            return true;
        }
    }

    public static void mergeCommandsIntoVanilla(SuggestionBox suggestionBox) {
        CommandDispatcher<SuggestionContext> target = ((CommandBoxAccessor) suggestionBox).relib$getDispatcher();
        Map<CommandNode<SuggestionContext>, CommandNode<SuggestionContext>> nodes = new HashMap<>();

        // Map our root straight to vanilla's root target
        nodes.put(DISPATCHER.getRoot(), target.getRoot());

        // Deep copy children over safely
        copyChildren(DISPATCHER.getRoot(), target.getRoot(), nodes);
    }

    private static void copyChildren(
            CommandNode<SuggestionContext> root,
            CommandNode<SuggestionContext> newRoot,
            Map<CommandNode<SuggestionContext>, CommandNode<SuggestionContext>> nodes
    ) {
        for (CommandNode<SuggestionContext> child : root.getChildren()) {
            // Generate an argument builder matching vanilla's source type expectation
            ArgumentBuilder<SuggestionContext, ?> builder = child.createBuilder();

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

            CommandNode<SuggestionContext> result = builder.build();
            nodes.put(child, result);
            newRoot.addChild(result);

            if (!child.getChildren().isEmpty()) {
                copyChildren(child, result, nodes);
            }
        }
    }
}
