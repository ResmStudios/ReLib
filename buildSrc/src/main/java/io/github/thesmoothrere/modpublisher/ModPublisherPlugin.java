package io.github.thesmoothrere.modpublisher;

import io.github.thesmoothrere.modpublisher.core.ModPublisherExtension;
import io.github.thesmoothrere.modpublisher.curseforge.PublishToCurseforgeTask;
import io.github.thesmoothrere.modpublisher.modrinth.PublishToModrinthTask;
import org.gradle.api.Plugin;
import org.gradle.api.Project;

public class ModPublisherPlugin implements Plugin<Project> {
    @Override
    public void apply(Project target) {
        ModPublisherExtension modPublisher = target.getExtensions()
                .create("modPublisher", ModPublisherExtension.class);

        target.getTasks().register("publishToCurseforge", PublishToCurseforgeTask.class,
                task -> task.getExtensionContainer().set(modPublisher));

        target.getTasks().register("publishToModrinth", PublishToModrinthTask.class,
                task -> task.getExtensionContainer().set(modPublisher));
    }
}
