package com.petstore.api.core.http;

import com.petstore.api.core.config.ApiCredentialsLoader;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecFactory {
    private RequestSpecFactory() {
    }

    public static RequestSpecification create(String baseUrl, boolean includeApiKey) {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .log(LogDetail.METHOD)
                .log(LogDetail.URI);

        if (includeApiKey) {
            String apiKey = ApiCredentialsLoader.getApiKey();
            if (apiKey != null && !apiKey.isBlank()) {
                builder.addHeader("api_key", apiKey);
            }
        }
        return builder.build();
    }
}
