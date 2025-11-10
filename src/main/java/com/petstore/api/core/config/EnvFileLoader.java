package com.petstore.api.core.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EnvFileLoader {
    private EnvFileLoader() {}

    public static Map<String, String> loadEnv() {
        Map<String, String> values = new HashMap<>();
        Path baseDir = Paths.get("").toAbsolutePath();

        // Search order: module dir .env.base, then repo root .env.base
        Path[] candidates = new Path[] {
                baseDir.resolve(".env.base"),
                baseDir.getParent() != null ? baseDir.getParent().resolve(".env.base") : null
        };

        for (Path p : candidates) {
            if (p == null) continue;
            if (Files.exists(p)) {
                merge(values, p);
            }
        }
        return values;
    }

    private static void merge(Map<String, String> target, Path file) {
        try {
            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
            for (String raw : lines) {
                String line = raw.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                int idx = line.indexOf('=');
                if (idx <= 0) continue;
                String key = line.substring(0, idx).trim();
                String value = line.substring(idx + 1).trim();
                if (!key.isEmpty()) {
                    target.putIfAbsent(key, value); // first one wins (module .env.base before root .env.base)
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read env file: " + file, e);
        }
    }
}


