package io.github.thesmoothrere.modpublisher.curseforge;

import io.github.thesmoothrere.modpublisher.core.PublisherConfig;
import org.gradle.api.Action;
import org.gradle.api.tasks.Nested;

public abstract class CurseforgeConfig extends PublisherConfig {
    public abstract String changelogType();

    public abstract Boolean isManualRelease();

    @Nested
    public abstract CurseforgeDependencies getDependencies();

    public void dependencies(Action<? super CurseforgeDependencies> action) {
        action.execute(getDependencies());
    }
}
