package io.github.thesmoothrere.modpublisher.core;

import java.util.Set;

public final class Constants {
    private Constants() {
        /* This utility class should not be instantiated */
    }

    public static final Set<String> VALID_RELEASE_TYPE = Set.of("release", "beta", "alpha");
    public static final Set<String> VALID_CHANGELOG_TYPE = Set.of("markdown", "text", "html");
}
