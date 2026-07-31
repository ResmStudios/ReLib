package io.github.thesmoothrere.modpublisher.core;

import io.github.thesmoothrere.modpublisher.curseforge.CurseforgeConfig;
import io.github.thesmoothrere.modpublisher.modrinth.ModrinthConfig;
import org.gradle.api.Action;
import org.gradle.api.file.RegularFileProperty;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Nested;

public abstract class ModPublisherExtension {
    public abstract Property<String> getDisplayName();

    public abstract Property<String> getVersion();

    public abstract Property<String> getReleaseType();

    public abstract Property<String> getChangelog();

    public abstract ListProperty<String> getVersions();

    public abstract ListProperty<String> getLoaders();

    public abstract Property<EnvType> getEnvironment();

    public abstract RegularFileProperty getFile();

    @Nested
    public abstract CurseforgeConfig getCurseforge();

    @Nested
    public abstract ModrinthConfig getModrinth();

    public void curseforge(Action<? super CurseforgeConfig> action) {
        action.execute(getCurseforge());
    }

    public void modrinth(Action<? super ModrinthConfig> action) {
        action.execute(getModrinth());
    }
}
