package io.github.thesmoothrere.modpublisher.modrinth;

import com.google.gson.Gson;
import io.github.thesmoothrere.modpublisher.modrinth.payload.ModrinthPayload;
import okhttp3.*;

import java.io.File;
import java.io.IOException;

public class ModrinthPublisher {
    private static final String UPLOAD_URL = "https://api.modrinth.com/v2/version";

    private final String token;
    private final Gson gson;
    private final OkHttpClient client;

    public ModrinthPublisher(String token) {
        this.token = token;
        this.gson = new Gson();
        this.client = new OkHttpClient();
    }

    public void publish(ModrinthPayload payload, File modJar) {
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
                .addFormDataPart("data", null, jsonBody)
                .addFormDataPart("file", modJar.getName(), modFile)
                .build();

        Request request = new Request.Builder()
                .url(UPLOAD_URL)
                .addHeader("Authorization", token)
                .addHeader("User-Agent", "TheSmoothRere/ModPublisher/1.0.0")
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Modrinth upload failed: " + response.code() + " " + response.message());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
