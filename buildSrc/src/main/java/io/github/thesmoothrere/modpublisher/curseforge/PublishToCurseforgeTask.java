package io.github.thesmoothrere.modpublisher.curseforge;

import io.github.thesmoothrere.modpublisher.core.ModPublisherExtension;
import io.github.thesmoothrere.modpublisher.curseforge.payload.CurseforgePayload;
import io.github.thesmoothrere.modpublisher.curseforge.payload.CurseforgeRelationItem;
import io.github.thesmoothrere.modpublisher.curseforge.payload.CurseforgeRelations;
import org.gradle.api.DefaultTask;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Internal;
import org.gradle.api.tasks.TaskAction;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public abstract class PublishToCurseforgeTask extends DefaultTask {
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
        ModPublisherExtension extension = getExtensionContainer().get();
        CurseforgeConfig curseforge = extension.getCurseforge();

        List<CurseforgeRelationItem> relationItems = new ArrayList<>();
        CurseforgeDependencies dependencies = curseforge.getDependencies();
        if (dependencies.getRequired().isPresent()) {
            dependencies.getRequired().get().forEach(pId -> relationItems.add(new CurseforgeRelationItem(pId, "requiredDependency")));
        }
        if (dependencies.getOptional().isPresent()) {
            dependencies.getOptional().get().forEach(pId -> relationItems.add(new CurseforgeRelationItem(pId, "optionalDependency")));
        }
        if (dependencies.getIncompatible().isPresent()) {
            dependencies.getIncompatible().get().forEach(pId -> relationItems.add(new CurseforgeRelationItem(pId, "incompatibleDependency")));
        }
        if (dependencies.getEmbedded().isPresent()) {
            dependencies.getEmbedded().get().forEach(pId -> relationItems.add(new CurseforgeRelationItem(pId, "embeddedLibrary")));
        }
        if (dependencies.getTool().isPresent()) {
            dependencies.getTool().get().forEach(pId -> relationItems.add(new CurseforgeRelationItem(pId, "tool")));
        }
        List<String> environment = switch (extension.getEnvironment().get()) {
            case CLIENT -> List.of("Client");
            case SERVER -> List.of("Server");
            case BOTH -> List.of("Client", "Server");
        };

        List<String> loaders = extension.getLoaders().get().stream()
                .map(this::capitalize)
                .toList();

        List<String> combinedGameVersions = new ArrayList<>();
        combinedGameVersions.addAll(extension.getVersions().get());
        combinedGameVersions.addAll(loaders);
        combinedGameVersions.addAll(environment);

        CurseforgePayload payload = new CurseforgePayload(
                extension.getDisplayName().get(),
                extension.getChangelog().get(),
                curseforge.getChangelogType().getOrElse("markdown"),
                extension.getReleaseType().getOrElse("release"),
                combinedGameVersions,
                curseforge.getManualRelease().getOrElse(false),
                new CurseforgeRelations(List.copyOf(relationItems))
        );

        String token = curseforge.getToken().get();
        String projectId = curseforge.getProjectId().get();
        File modJar = extension.getFile().get().getAsFile();

        new CurseforgePublisher(token, projectId).publish(payload, modJar);
    }

    private String capitalize(String value) {
        if (value == null || value.isEmpty()) return value;
        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }
}
