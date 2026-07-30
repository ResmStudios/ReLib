package io.github.thesmoothrere.modpublisher;

import io.github.thesmoothrere.modpublisher.core.ModPublisherExtension;
import org.gradle.api.Plugin;
import org.gradle.api.Project;

public class ModPublisherPlugin implements Plugin<Project> {
    @Override
    public void apply(Project target) {
        ModPublisherExtension modPublisher = target.getExtensions()
                .create("modPublisher", ModPublisherExtension.class);
    }
}
