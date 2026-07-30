package io.github.thesmoothrere.modpublisher.core;

import org.gradle.api.provider.Property;

public abstract class PublisherConfig {
    public abstract Property<String> getToken();

    public abstract Property<String> getProjectId();
}
