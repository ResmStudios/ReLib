package io.github.thesmoothrere.modpublisher.curseforge;

import org.gradle.api.provider.ListProperty;
import org.gradle.api.tasks.Input;

public abstract class CurseforgeDependencies {
    @Input
    public abstract ListProperty<String> getRequired();

    @Input
    public abstract ListProperty<String> getOptional();

    @Input
    public abstract ListProperty<String> getIncompatible();

    @Input
    public abstract ListProperty<String> getEmbedded();

    @Input
    public abstract ListProperty<String> getTool();

    public void required(String slug) {
        getRequired().add(slug);
    }

    public void optional(String slug) {
        getOptional().add(slug);
    }

    public void incompatible(String slug) {
        getIncompatible().add(slug);
    }

    public void embedded(String slug) {
        getEmbedded().add(slug);
    }

    public void tool(String slug) {
        getTool().add(slug);
    }
}
