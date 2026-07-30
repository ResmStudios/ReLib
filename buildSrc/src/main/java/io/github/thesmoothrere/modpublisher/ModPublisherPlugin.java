package io.github.thesmoothrere.modpublisher;

import io.github.thesmoothrere.modpublisher.core.ModPublisherExtension;
import io.github.thesmoothrere.modpublisher.curseforge.PublishToCurseforgeTask;
import io.github.thesmoothrere.modpublisher.modrinth.PublishToModrinthTask;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.tasks.TaskProvider;

public class ModPublisherPlugin implements Plugin<Project> {
    @Override
    public void apply(Project target) {
        ModPublisherExtension modPublisher = target.getExtensions()
                .create("modPublisher", ModPublisherExtension.class);

        TaskProvider<PublishToCurseforgeTask> publishToCurseforge =
                target.getTasks().register("publishToCurseforge", PublishToCurseforgeTask.class,
                        task -> task.getExtensionContainer().set(modPublisher));

        TaskProvider<PublishToModrinthTask> publishToModrinth =
                target.getTasks().register("publishToModrinth", PublishToModrinthTask.class,
                        task -> task.getExtensionContainer().set(modPublisher));

        target.getTasks().register("publishModToAll", Task.class,
                task -> task.dependsOn(publishToModrinth, publishToCurseforge));
    }
}
