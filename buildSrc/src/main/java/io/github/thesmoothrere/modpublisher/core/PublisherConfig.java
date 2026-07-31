package io.github.thesmoothrere.modpublisher.core;

import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;

public abstract class PublisherConfig {
    @Input
    public abstract Property<String> getToken();

    @Input
    public abstract Property<String> getProjectId();
}
