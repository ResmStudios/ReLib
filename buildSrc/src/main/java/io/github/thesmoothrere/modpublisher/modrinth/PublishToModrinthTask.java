package io.github.thesmoothrere.modpublisher.modrinth;

import io.github.thesmoothrere.modpublisher.core.ModPublisherExtension;
import io.github.thesmoothrere.modpublisher.modrinth.payload.ModrinthDependencyItem;
import io.github.thesmoothrere.modpublisher.modrinth.payload.ModrinthPayload;
import org.gradle.api.DefaultTask;
import org.gradle.api.tasks.Internal;
import org.gradle.api.tasks.TaskAction;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public abstract class PublishToModrinthTask extends DefaultTask {
    private ModPublisherExtension extensionContainer;

    @Internal
    public ModPublisherExtension getExtensionContainer() {
        return this.extensionContainer;
    }

    public void setExtensionContainer(ModPublisherExtension extensionContainer) {
        this.extensionContainer = extensionContainer;
    }

    @TaskAction
    public void executeUpload() {
        ModPublisherExtension extension = getExtensionContainer();
        ModrinthConfig modrinthConfig = extension.getModrinth();

        List<ModrinthDependencyItem> dependencyItems = new ArrayList<>();
        ModrinthDependencies dependencies = modrinthConfig.getDependencies();
        if (dependencies.getRequired().isPresent()) {
            dependencies.getRequired().get().forEach(pId -> dependencyItems.add(new ModrinthDependencyItem(pId, "required")));
        }
        if (dependencies.getOptional().isPresent()) {
            dependencies.getOptional().get().forEach(pId -> dependencyItems.add(new ModrinthDependencyItem(pId, "optional")));
        }
        if (dependencies.getIncompatible().isPresent()) {
            dependencies.getIncompatible().get().forEach(pId -> dependencyItems.add(new ModrinthDependencyItem(pId, "incompatible")));
        }
        if (dependencies.getEmbedded().isPresent()) {
            dependencies.getEmbedded().get().forEach(pId -> dependencyItems.add(new ModrinthDependencyItem(pId, "embedded")));
        }
        String environment = switch (extension.getEnvironment().get()) {
            case CLIENT -> "client_only";
            case SERVER -> "server_only";
            case BOTH -> "client_and_server";
        };

        ModrinthPayload payload = new ModrinthPayload(
                modrinthConfig.getProjectId().get(),
                List.of("file"),
                extension.getDisplayName().get(),
                extension.getVersion().get(),
                extension.getChangelog().get(),
                List.copyOf(dependencyItems),
                extension.getVersions().get(),
                extension.getReleaseType().getOrElse("release"),
                extension.getLoaders().get(),
                modrinthConfig.getFeatured().getOrElse(true),
                modrinthConfig.getStatus().getOrElse("listed"),
                environment
        );

        String token = modrinthConfig.getToken().get();
        File modJar = extension.getFile().get().getAsFile();

        new ModrinthPublisher(token).publish(payload, modJar);
    }
}
