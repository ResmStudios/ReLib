package io.github.thesmoothrere.modpublisher.curseforge;

import com.google.gson.Gson;
import io.github.thesmoothrere.modpublisher.curseforge.payload.CurseforgePayload;
import okhttp3.*;

import java.io.File;
import java.io.IOException;

public class CurseforgePublisher {
    private static final String UPLOAD_URL = "https://minecraft.curseforge.com/api/projects/%s/upload-file";

    private final String token;
    private final String projectId;
    private final Gson gson;
    private final OkHttpClient client;

    public CurseforgePublisher(String token, String projectId) {
        this.token = token;
        this.projectId = projectId;
        this.gson = new Gson();
        this.client = new OkHttpClient();
    }

    public void publish(CurseforgePayload payload, File modJar) {
        RequestBody jsonBody = RequestBody.create(
                gson.toJson(payload),
                MediaType.get("application/json")
        );

        RequestBody modFile = RequestBody.create(
                modJar,
                MediaType.get("application/java-archive")
        );

        MultipartBody body = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("metadata", null, jsonBody)
                .addFormDataPart("file", modJar.getName(), modFile)
                .build();

        Request request = new Request.Builder()
                .url(UPLOAD_URL.formatted(projectId))
                .addHeader("X-Api-Token", token)
                .addHeader("User-Agent", "TheSmoothRere/ModPublisher/1.0.0")
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Curseforge upload failed: " + response.code() + " " + response.message());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
