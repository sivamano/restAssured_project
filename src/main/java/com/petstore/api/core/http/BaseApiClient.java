package com.petstore.api.core.http;

import java.util.List;

import static io.restassured.RestAssured.given;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public abstract class BaseApiClient {
    protected final RequestSpecification spec;

    protected BaseApiClient(RequestSpecification spec) {
        this.spec = spec;
    }

    protected ValidatableResponse get(String path) {
        return given().spec(spec)
                .when().get(path)
                .then();
    }

    protected ValidatableResponse get(String path, String param, List<String> paramValues) {
    return  given()
            .spec(spec)
            .queryParams(param, paramValues)
            .when()
            .get(path)
            .then();
}

    protected ValidatableResponse post(String path, Object body) {
        return given().spec(spec)
                .body(body)
                .when().post(path)
                .then();
    }

    protected ValidatableResponse put(String path, Object body) {
        return  given().spec(spec)
                .body(body)
                .when().put(path)
                .then();
    }

    protected ValidatableResponse delete(String path) {
        return  given().spec(spec)
                .when().delete(path)
                .then();
    }
}


