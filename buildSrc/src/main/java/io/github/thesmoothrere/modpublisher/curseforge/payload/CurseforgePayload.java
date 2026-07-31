package io.github.thesmoothrere.modpublisher.curseforge.payload;

import com.google.gson.annotations.SerializedName;

import javax.annotation.Nullable;
import java.util.List;

public record CurseforgePayload(
        @SerializedName("displayName") String displayName,
        @SerializedName("changelog") String changelog,
        @SerializedName("changelogType") String changelogType,
        @SerializedName("releaseType") String releaseType,
//        @SerializedName("gameVersions") List<Integer> gameVersions,
        @SerializedName("gameVersionNames") List<String> gameVersionNames,
        @SerializedName("isMarkedForManualRelease") Boolean isMarkedForManualRelease,
        @SerializedName("relations") @Nullable CurseforgeRelations relations
) {
}
