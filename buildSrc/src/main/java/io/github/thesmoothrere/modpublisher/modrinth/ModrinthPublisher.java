package io.github.thesmoothrere.modpublisher.modrinth;

import com.google.gson.Gson;
import io.github.thesmoothrere.modpublisher.modrinth.payload.ModrinthPayload;

import java.io.File;

public class ModrinthPublisher {
    private static final String UPLOAD_URL = "https://api.modrinth.com/v2/version";

    private final String token;
    private final Gson gson;

    public ModrinthPublisher(String token) {
        this.token = token;
        this.gson = new Gson();
    }

    public void publish(ModrinthPayload payload, File modJar) {
    }
}
