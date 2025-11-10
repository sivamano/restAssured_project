package com.petstore.api.utils;

import java.util.List;

import com.petstore.api.core.clients.PetApi;
import com.petstore.api.core.model.ApiError;
import com.petstore.api.core.model.Pet;

import io.restassured.common.mapper.TypeRef;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public final class PetApiHelper {

    private PetApiHelper() {}

    public static Pet postPet(PetApi petApi, Pet toCreate, int responseCode) {
        return switch (responseCode) {
            case 200 -> petApi.postPet(toCreate)
                    .statusCode(responseCode)
                    .body(matchesJsonSchemaInClasspath("schemas/pet.json"))
                    .log().ifValidationFails()
                    .extract().as(Pet.class);
            case 405 -> {
                petApi.postPet(toCreate)
                        .statusCode(responseCode)
                        .log().ifValidationFails();
                yield null;
            }
            default -> throw new IllegalArgumentException("Unsupported response code: " + responseCode);
        };
    }

    public static void postPetExpecting(PetApi petApi, Pet toCreate, int responseCode) {
        petApi.postPet(toCreate)
                .statusCode(responseCode)
                .log().ifValidationFails();
    }

    public static Pet getPet(PetApi petApi, long id, int responseCode) {
        return petApi.getPet(id)
                .statusCode(responseCode)
                .body(matchesJsonSchemaInClasspath("schemas/pet.json"))
                .log().ifValidationFails()
                .extract().as(Pet.class);
    }

    public static ApiError getPetError(PetApi petApi, long id, int responseCode) {
        return petApi.getPet(id)
                .statusCode(responseCode)
                .body(matchesJsonSchemaInClasspath("schemas/pet_message.json"))
                .log().ifValidationFails()
                .extract().as(ApiError.class);
    }

    public static Pet putPet(PetApi petApi, Pet toUpdate, int responseCode) {
        return switch (responseCode) {
            case 200 -> petApi.updatePet(toUpdate)
                    .statusCode(responseCode)
                    .body(matchesJsonSchemaInClasspath("schemas/pet.json"))
                    .log().ifValidationFails()
                    .extract().as(Pet.class);
            case 400, 404, 405 -> {
                petApi.updatePet(toUpdate)
                        .statusCode(responseCode)
                        .log().ifValidationFails();
                yield null;
            }
            default -> throw new IllegalArgumentException("Unsupported response code: " + responseCode);
        };
    }

    public static void putPetExpecting(PetApi petApi, Pet toUpdate, int responseCode) {
        petApi.updatePet(toUpdate)
                .statusCode(responseCode)
                .log().ifValidationFails();
    }

    public static ApiError deletePet(PetApi petApi, long id, int responseCode, boolean schemaValidation) {
        if (schemaValidation) {
            return petApi.deletePet(id)
                    .statusCode(responseCode)
                    .body(matchesJsonSchemaInClasspath("schemas/pet_message.json"))
                    .log().ifValidationFails()
                    .extract().as(ApiError.class);
        } else {
            petApi.deletePet(id)
                    .statusCode(responseCode)
                    .log().ifValidationFails();
            return null;
        }
    }

    public static List<Pet> getPetsByStatus(PetApi petApi, List<String> status, int responseCode) {
        return switch (responseCode) {
            case 200 -> petApi.getPetsByStatus(status)
                    .statusCode(responseCode)
                    .log().ifValidationFails()
                    .extract().as(new TypeRef<List<Pet>>() {});
            case 400 -> {
                petApi.getPetsByStatus(status)
                        .statusCode(responseCode)
                        .log().ifValidationFails();
                yield null;
            }
            default -> throw new IllegalArgumentException("Unsupported response code: " + responseCode);
        };
    }
}


