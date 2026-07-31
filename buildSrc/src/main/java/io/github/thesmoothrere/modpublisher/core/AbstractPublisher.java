package io.github.thesmoothrere.modpublisher.core;

import com.google.gson.Gson;
import io.github.thesmoothrere.modpublisher.exception.PlatformPublishFailedException;
import okhttp3.*;

import java.io.File;
import java.io.IOException;

public abstract class AbstractPublisher {
    protected static final MediaType JSON = MediaType.get("application/json");
    protected static final MediaType JAR = MediaType.get("application/java-archive");
    protected static final OkHttpClient CLIENT = new OkHttpClient();
    protected static final Gson GSON = new Gson();

    protected void upload(
            String platform,
            String url,
            String authHeader, String authValue,
            String jsonPartName, Object payload,
            File modJar
    ) {
        RequestBody metadata = RequestBody.create(
                GSON.toJson(payload),
                JSON
        );

        RequestBody file = RequestBody.create(
                modJar,
                JAR
        );

        MultipartBody body = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(jsonPartName, null, metadata)
                .addFormDataPart("file", modJar.getName(), file)
                .build();

        Request request = new Request.Builder()
                .url(url)
                .header(authHeader, authValue)
                .header("User-Agent", "TheSmoothRere/ModPublisher/1.0.0")
                .post(body)
                .build();

        try (Response response = CLIENT.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new PlatformPublishFailedException(
                        platform + " upload failed: " + response.code() + " " + response.body().string()
                );
            }
        } catch (IOException e) {
            throw new RuntimeException(platform + " upload failed trhow " + e.getMessage(), e);
        }
    }
}
