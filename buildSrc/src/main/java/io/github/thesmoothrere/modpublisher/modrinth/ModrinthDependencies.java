package io.github.thesmoothrere.modpublisher.modrinth;

import org.gradle.api.provider.ListProperty;
import org.gradle.api.tasks.Input;

public abstract class ModrinthDependencies {
    @Input
    public abstract ListProperty<String> getRequired();

    @Input
    public abstract ListProperty<String> getOptional();

    @Input
    public abstract ListProperty<String> getIncompatible();

    @Input
    public abstract ListProperty<String> getEmbedded();

    public void required(String projectId) {
        getRequired().add(projectId);
    }

    public void optional(String projectId) {
        getOptional().add(projectId);
    }

    public void incompatible(String projectId) {
        getIncompatible().add(projectId);
    }

    public void embedded(String projectId) {
        getEmbedded().add(projectId);
    }
}
