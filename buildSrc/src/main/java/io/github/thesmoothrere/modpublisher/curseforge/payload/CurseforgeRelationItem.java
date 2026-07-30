package io.github.thesmoothrere.modpublisher.curseforge.payload;

import com.google.gson.annotations.SerializedName;

public record CurseforgeRelationItem(
        @SerializedName("projectID") String projectId,
        @SerializedName("type") String type
) {
}
