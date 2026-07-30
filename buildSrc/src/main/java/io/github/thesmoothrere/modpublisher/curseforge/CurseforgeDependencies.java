package io.github.thesmoothrere.modpublisher.curseforge;

import org.gradle.api.provider.ListProperty;

public abstract class CurseforgeDependencies {
    public abstract ListProperty<String> getRequired();

    public abstract ListProperty<String> getOptional();

    public abstract ListProperty<String> getIncompatible();

    public abstract ListProperty<String> getEmbedded();

    public abstract ListProperty<String> getTool();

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

    public void tool(String projectId) {
        getTool().add(projectId);
    }
}
