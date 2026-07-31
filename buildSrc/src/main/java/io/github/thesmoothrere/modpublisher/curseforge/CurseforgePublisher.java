package io.github.thesmoothrere.modpublisher.curseforge;

import io.github.thesmoothrere.modpublisher.core.AbstractPublisher;
import io.github.thesmoothrere.modpublisher.curseforge.payload.CurseforgePayload;

import java.io.File;

public class CurseforgePublisher extends AbstractPublisher {
    private static final String UPLOAD_URL =
            "https://minecraft.curseforge.com/api/projects/%s/upload-file";

    private final String token;
    private final String projectId;

    public CurseforgePublisher(String token, String projectId) {
        this.token = token;
        this.projectId = projectId;
    }

    public void publish(CurseforgePayload payload, File modJar) {
        upload(
                "CurseForge", UPLOAD_URL.formatted(projectId),
                "X-Api-Token", token,
                "metadata", payload, modJar
        );
    }
}
