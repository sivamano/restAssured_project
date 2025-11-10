package com.petstore.api.tests.pet;

import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.petstore.api.base.TestBase;
import com.petstore.api.core.clients.PetApi;
import com.petstore.api.core.model.ApiError;
import com.petstore.api.core.model.Pet;
import com.petstore.api.testdata.PetTestDataGenerator;
import com.petstore.api.utils.PetApiHelper;

import io.qameta.allure.Issue;

public class DeletePetTest extends TestBase {
    private long id;

    @BeforeMethod()
    public void createPet() {
        Pet toCreate = PetTestDataGenerator.generatePetWithRequiredFieldsOnly();
        id = PetApiHelper.postPet(petApi, toCreate, 200).getId();
    }

    @Test(groups = { "smoke", "delete_a_pet_1" })
    public void delete_a_pet_by_providing_a_valid_pet_id() {
        ApiError deletedPet = new ApiError(200, "unknown", String.valueOf(id));
        ApiError delRes = PetApiHelper.deletePet(petApi, id, 200, true);

        Assertions.assertThat(delRes.getCode()).isEqualTo(deletedPet.getCode());
        Assertions.assertThat(delRes.getType()).isEqualTo(deletedPet.getType());
        Assertions.assertThat(delRes.getMessage()).isEqualTo(deletedPet.getMessage());
    }

    @Test(groups = { "smoke", "delete_a_pet_3" ,"defect" },enabled=false)
    @Issue("bug_pet_api_0001: Should return 401 but currently returns 200")
    public void add_a_pet_without_apiKey_header() {
        PetApi petApiNoAuth = newPetApiWithoutApiKey();
        PetApiHelper.deletePet(petApiNoAuth, id, 401, false);
    }

    @Test(groups = { "smoke", "delete_a_pet_4"})
    public void delete_a_pet_by_providing_a_invalid_id() {
        PetApiHelper.deletePet(petApi, -2, 404, false);
    }
}
