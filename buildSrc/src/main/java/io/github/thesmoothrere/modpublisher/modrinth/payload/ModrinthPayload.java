package io.github.thesmoothrere.modpublisher.modrinth.payload;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public record ModrinthPayload(
        @SerializedName("project_id") String projectId, // required
        @SerializedName("file_parts") List<String> fileParts, // required
        @SerializedName("name") String name,
        @SerializedName("version_number") String versionNumber,
        @SerializedName("changelog") String changelog,
        @SerializedName("dependencies") List<ModrinthDependencyItem> dependencies,
        @SerializedName("game_versions") List<String> gameVersions,
        @SerializedName("version_type") String versionType,
        @SerializedName("loaders") List<String> loaders,
        @SerializedName("featured") Boolean featured,
        @SerializedName("status") String status,
        @SerializedName("environment") String environment
) {
}
