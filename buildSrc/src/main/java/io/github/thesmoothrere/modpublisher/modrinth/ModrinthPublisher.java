package io.github.thesmoothrere.modpublisher.modrinth;

import io.github.thesmoothrere.modpublisher.modrinth.payload.ModrinthPayload;

import java.io.File;

public class ModrinthPublisher {
    private final String token;

    public ModrinthPublisher(String token) {
        this.token = token;
    }

    public void publish(ModrinthPayload payload, File modJar) {
    }
}
