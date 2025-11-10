package com.petstore.api.core.config;

import java.util.Map;

public final class ApiCredentialsLoader {
    private ApiCredentialsLoader() {}

    /**
     * Gets the API key from the JVM property, environment variable, or file.
     * @return the API key
     */
    public static String getApiKey() {
        //JVM Property   -DapiKey
        String fromProp = System.getProperty("apiKey");
        if (fromProp != null && !fromProp.isBlank()) return fromProp;

        //Environment Variable  API_KEY
        String fromEnv = System.getenv("API_KEY");
        if (fromEnv != null && !fromEnv.isBlank()) return fromEnv;

        //File .env.base API_KEY
        Map<String, String> fileEnv = EnvFileLoader.loadEnv();
        String fromFile = fileEnv.get("API_KEY");
        return fromFile == null ? "" : fromFile;

        
    }
}


