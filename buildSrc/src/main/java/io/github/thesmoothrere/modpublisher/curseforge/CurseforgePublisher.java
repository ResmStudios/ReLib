package io.github.thesmoothrere.modpublisher.curseforge;

import com.google.gson.Gson;
import io.github.thesmoothrere.modpublisher.curseforge.payload.CurseforgePayload;

import java.io.File;

public class CurseforgePublisher {
    private static final String UPLOAD_URL = "https://minecraft.curseforge.com/api/projects/%s/upload-file";

    private final String token;
    private final String projectId;
    private final Gson gson;

    public CurseforgePublisher(String token, String projectId) {
        this.token = token;
        this.projectId = projectId;
        this.gson = new Gson();
    }

    public void publish(CurseforgePayload payload, File modJar) {
    }
}
