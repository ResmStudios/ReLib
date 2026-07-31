package io.github.thesmoothrere.modpublisher.modrinth;

import io.github.thesmoothrere.modpublisher.core.PublisherConfig;
import org.gradle.api.Action;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Nested;

public abstract class ModrinthConfig extends PublisherConfig {
    public abstract Property<Boolean> getFeatured();

    public abstract Property<String> getStatus();

    public abstract Property<String> getEnvironment();

    @Nested
    public abstract ModrinthDependencies getDependencies();

    public void dependencies(Action<? super ModrinthDependencies> action) {
        action.execute(getDependencies());
    }
}
