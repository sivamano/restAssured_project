package com.petstore.api.core.clients;

import java.util.List;

import com.petstore.api.core.config.EndpointsResolver;
import com.petstore.api.core.http.BaseApiClient;
import com.petstore.api.core.model.Pet;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public final class PetApi extends BaseApiClient {
    public PetApi(RequestSpecification spec) {
        super(spec);
    }

    /**
     * Creates a new pet resource.
     * @param pet fully formed pet payload to create
     * @return a ValidatableResponse for assertions
     */
    @Step("Create pet")
    public ValidatableResponse postPet(Pet pet) {
        String path = EndpointsResolver.url("pet", "createPet");
        return post(path, pet);
    }

    /** 
     * Retrieves a pet by its unique identifier.
     * @param id pet identifier
     * @return a ValidatableResponse for assertions
     */
    @Step("Get pet by id {id}")
    public ValidatableResponse getPet(long id) {
        String template = EndpointsResolver.url("pet", "getPet");
        String path = template.replace("{petId}", String.valueOf(id));
        return get(path);
    }

    /**
     * Retrieves pets matching any of the provided statuses.
     * @param status list of statuses (e.g., available, pending, sold)
     * @return a ValidatableResponse for assertions
     */
    @Step("Find pets by status {status}")
    public ValidatableResponse getPetsByStatus(List<String> status) {
        String path = EndpointsResolver.url("pet", "getPetByStatus");
        return get(path,"status", status);
    }

    /**
     * Updates an existing pet. The behavior depends on the backend contract:
     * may upsert or strictly require an existing id.
     * @param pet pet payload with fields to update
     * @return a ValidatableResponse for assertions
     */
    @Step("Update pet")
    public ValidatableResponse updatePet(Pet pet) {
        String path = EndpointsResolver.url("pet", "updatePet");
        return put(path, pet);
    }

    /**
     * Deletes a pet by id.
     * @param id pet identifier
     * @return a ValidatableResponse for assertions
     */
    @Step("Delete pet {id}")
    public ValidatableResponse deletePet(long id) {
        String template = EndpointsResolver.url("pet", "deletePet");
        String path = template.replace("{petId}", String.valueOf(id));
        return delete(path);
    }

}

