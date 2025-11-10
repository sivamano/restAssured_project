package com.petstore.api.core.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

public final class EndpointsResolver {
    private static Map<String, Object> cache;

    private EndpointsResolver() {}

    @SuppressWarnings("unchecked")
    private static Map<String, Object> root() {
        if (cache == null) {
            try (InputStream in = EndpointsResolver.class.getResourceAsStream("/config/endpoints.yml")) {
                if (in == null) throw new IllegalStateException("endpoints.yml not found on classpath");
                ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
                cache = mapper.readValue(in, Map.class);
            } catch (IOException e) {
                throw new IllegalStateException("Failed to read endpoints.yml", e);
            }
        }
        return cache;
    }

    @SuppressWarnings("unchecked")
    public static String url(String service, String operation) {
        String apiType = System.getProperty("apiType", "public");  
        Map<String, Object> typeNode = (Map<String, Object>) root().get(apiType);
        if (typeNode == null) throw new IllegalStateException("section missing in endpoints.yml: " + apiType);
        Map<String, Object> serviceNode = (Map<String, Object>) typeNode.get(service);
        if (serviceNode == null) throw new IllegalStateException("service not found: " + service);
        Map<String, Object> operationNode = (Map<String, Object>) serviceNode.get(operation);
        if (operationNode == null) throw new IllegalStateException("operation not found: " + operation);
        Object url = operationNode.get("url");
        if (url == null) throw new IllegalStateException("url missing for operation: " + operation);
        return String.valueOf(url);
    }
}


