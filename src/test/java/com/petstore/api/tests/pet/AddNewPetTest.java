package com.petstore.api.tests.pet;

import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

import com.petstore.api.base.TestBase;
import com.petstore.api.core.clients.PetApi;
import com.petstore.api.core.model.Pet;
import com.petstore.api.testdata.PetTestDataGenerator;
import com.petstore.api.utils.PetApiHelper;

import io.qameta.allure.Issue;

public class AddNewPetTest extends TestBase {

    @Test(groups = { "smoke", "add_new_pet_1" })
    public void add_a_pet_with_all_valid_values() {
        Pet toCreate = PetTestDataGenerator.generateValidPet();
        Pet postRes = PetApiHelper.postPet(petApi, toCreate, 200);

        Assertions.assertThat(postRes.getId()).isEqualTo(toCreate.getId());
        Assertions.assertThat(postRes.getCategory().getId()).isEqualTo(toCreate.getCategory().getId());
        Assertions.assertThat(postRes.getCategory().getName()).isEqualTo(toCreate.getCategory().getName());
        Assertions.assertThat(postRes.getName()).isEqualTo(toCreate.getName());
        Assertions.assertThat(postRes.getPhotoUrls()).isEqualTo(toCreate.getPhotoUrls());
        Assertions.assertThat(postRes.getTags().get(0).getId()).isEqualTo(toCreate.getTags().get(0).getId());
        Assertions.assertThat(postRes.getTags().get(0).getName()).isEqualTo(toCreate.getTags().get(0).getName());
        Assertions.assertThat(postRes.getStatus()).isEqualTo(toCreate.getStatus());
    }

    @Test(groups = { "smoke", "add_new_pet_2" })
    public void add_a_pet_with_required_fields_alone() {
        Pet toCreate = PetTestDataGenerator.generatePetWithRequiredFieldsOnly();
        Pet postRes = PetApiHelper.postPet(petApi, toCreate, 200);

        Assertions.assertThat(postRes.getName()).isEqualTo(toCreate.getName());
        Assertions.assertThat(postRes.getPhotoUrls()).isEqualTo(toCreate.getPhotoUrls());
    }

    @Test(groups = { "smoke", "add_new_pet_3" })
    public void add_a_pet_with_status_sold() {
        Pet toCreate = PetTestDataGenerator.generatePetWithStatusSold();
        Pet postRes = PetApiHelper.postPet(petApi, toCreate, 200);

        Assertions.assertThat(postRes.getStatus()).isEqualTo(toCreate.getStatus());
    }

    @Test(groups = { "smoke", "add_new_pet_4" })
    public void add_a_pet_with_status_pending() {
        Pet toCreate = PetTestDataGenerator.generatePetWithStatusPending();
        Pet postRes = PetApiHelper.postPet(petApi, toCreate, 200);

        Assertions.assertThat(postRes.getStatus()).isEqualTo(toCreate.getStatus());
    }

    @Test(groups = { "smoke", "add_new_pet_5" })
    public void add_a_pet_with_multiple_photoUrls() {
        Pet toCreate = PetTestDataGenerator.generatePetWithMultiplePhotoUrls();
        Pet postRes = PetApiHelper.postPet(petApi, toCreate, 200);

        Assertions.assertThat(postRes.getPhotoUrls()).isEqualTo(toCreate.getPhotoUrls());

    }

    @Test(groups = { "smoke", "add_new_pet_6","defect" },enabled=false)
    @Issue("bug_pet_api_0001:Should return 401 but currently returns 200")
    public void add_a_pet_without_apiKey_header() {
        Pet toCreate = PetTestDataGenerator.generatePetWithRequiredFieldsOnly();

        PetApi petApiNoAuth = newPetApiWithoutApiKey();
        PetApiHelper.postPetExpecting(petApiNoAuth, toCreate, 401);
    }

    @Test(groups = { "smoke", "add_new_pet_7" ,"defect" },enabled=false)
    @Issue("bug_pet_api_0002: Should return 405 but currently returns 200")
    public void add_a_pet_without_required_fields() {
        Pet toCreate = PetTestDataGenerator.generatePetWithoutRequiredFields();
        PetApiHelper.postPet(petApi, toCreate, 405);
    }

    @Test(groups = { "smoke", "add_new_pet_8" ,"defect" },enabled=false)
    @Issue("bug_pet_api_0003: Should return 405 but currently returns 200")
    public void add_a_pet_with_invalid_value_in_status() {
        Pet toCreate = PetTestDataGenerator.generatePetWithInvalidStatus();
        PetApiHelper.postPet(petApi, toCreate, 405);
    }

  
    @Test(groups = { "smoke", "add_new_pet_9" ,"defect" }, enabled=false)
    @Issue("bug_pet_api_0004: Should return 405 but currently returns 200")
    public void add_a_pet_with_duplicate_id_should_conflict() {
        
        Pet toCreate = PetTestDataGenerator.generateValidPet();
        Pet created = PetApiHelper.postPet(petApi, toCreate, 200);
        Pet duplicate = new Pet(created.getId(), created.getCategory(), "Duplicate", created.getPhotoUrls(),
                created.getTags(), created.getStatus());
        PetApiHelper.postPet(petApi, duplicate, 405);
        
    }

   
}
