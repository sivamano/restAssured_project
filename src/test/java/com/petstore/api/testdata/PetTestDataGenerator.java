package com.petstore.api.testdata;

import java.util.ArrayList;
import java.util.List;

import com.github.javafaker.Faker;
import com.petstore.api.core.model.Pet;
import com.petstore.api.core.model.Pet.Category;
import com.petstore.api.core.model.Pet.Tag;


public class PetTestDataGenerator {

    private static final Faker faker = new Faker();

    public static long generateId() {
        return 100_000L + faker.number().numberBetween(1, 899_999L);
    }

    public static String generateName() {
        return faker.animal().name();
    }

    public static List<String> generatePhotoUrls() {
        return List.of(faker.internet().url());
    }

    public static List<String> generatePhotoUrls(int count) {
        List<String> urls = new ArrayList<>();
        for(int i=0; i< count; i++)
        {
            urls.add(faker.internet().url());
        }
        return urls;
    }

    public static Category generateCategory() {
        return new Category(
            faker.number().numberBetween(100, 999),
            faker.lorem().word()
        );
    }

    public static List<Tag> generateTags() {
        return List.of(
            new Tag(faker.number().numberBetween(1, 1000), faker.lorem().word())
        );
    }

    public static String generateValidStatus() {
        return faker.options().option("available", "pending", "sold");
    }

    public static String generateInvalidStatus() {
        return faker.lorem().word();
    }

    public static Pet generateValidPet() {
        return new PetBuilder()
                .withId(generateId())
                .withName(generateName())
                .withPhotoUrls(generatePhotoUrls())
                .withCategory(generateCategory())
                .withTags(generateTags())
                .withStatus(generateValidStatus())
                .build();
    }

    public static Pet generatePetWithRequiredFieldsOnly() {
        return new PetBuilder()
                .withName(generateName())
                .withPhotoUrls(generatePhotoUrls())
                .build();
    }

    public static Pet generatePetWithoutRequiredFields() {
        return new PetBuilder()
                .withId(generateId())
                .withCategory(generateCategory())
                .withTags(generateTags())
                .withStatus(generateValidStatus())
                .build();
    }

    public static Pet generatePetWithStatusSold() {
        return new PetBuilder()
                .withId(generateId())
                .withName(generateName())
                .withPhotoUrls(generatePhotoUrls())
                .withCategory(generateCategory())
                .withTags(generateTags())
                .withStatus("sold")
                .build();
    }

    public static Pet generatePetWithStatusPending() {
        return new PetBuilder()
                .withId(generateId())
                .withName(generateName())
                .withPhotoUrls(generatePhotoUrls())
                .withCategory(generateCategory())
                .withTags(generateTags())
                .withStatus("pending")
                .build();
    }

    public static Pet generatePetWithMultiplePhotoUrls() {
        return new PetBuilder()
                .withId(generateId())
                .withName(generateName())
                .withPhotoUrls(generatePhotoUrls(3))
                .withCategory(generateCategory())
                .withTags(generateTags())
                .withStatus(generateValidStatus())
                .build();
    }

    public static Pet generatePetWithInvalidStatus() {
        return new PetBuilder()
                .withId(generateId())
                .withName(generateName())
                .withPhotoUrls(generatePhotoUrls())
                .withCategory(generateCategory())
                .withTags(generateTags())
                .withStatus(generateInvalidStatus())
                .build();
    }
}

