package com.petstore.api.core.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public final class EnvBaseUrlLoader {
    private EnvBaseUrlLoader() {}

    @SuppressWarnings("unchecked")
    public static String loadBaseUrl(String env) {
        Map<String, Object> root = readYaml("/config/environmentBaseUrl.yml");
        if (root == null || root.isEmpty()) {
            throw new IllegalStateException("environmentBaseUrl.yml is missing or empty");
        }
        Object envNode = root.get(env);
        if (!(envNode instanceof Map)) {
            throw new IllegalStateException("No baseUrl config for env: " + env);
        }
        Object baseUrl = ((Map<String, Object>) envNode).get("baseUrl");
        if (baseUrl == null) {
            throw new IllegalStateException("baseUrl not defined for env: " + env);
        }
        return String.valueOf(baseUrl);
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> readYaml(String path) {
        try (InputStream in = EnvBaseUrlLoader.class.getResourceAsStream(path)) {
            if (in == null) {
                return Map.of();
            }
            ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
            return mapper.readValue(in, Map.class);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read yaml: " + path, e);
        }
    }
}


