package io.github.thesmoothrere.modpublisher.modrinth.payload;

import com.google.gson.annotations.SerializedName;

public record ModrinthDependencyItem(
        @SerializedName("project_id") String projectId,
        @SerializedName("dependency_type") String dependencyType
) {
}
