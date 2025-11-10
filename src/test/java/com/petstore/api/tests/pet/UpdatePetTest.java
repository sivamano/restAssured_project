package com.petstore.api.tests.pet;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.petstore.api.base.TestBase;
import com.petstore.api.core.clients.PetApi;
import com.petstore.api.core.model.Pet;
import com.petstore.api.core.model.Pet.Category;
import com.petstore.api.core.model.Pet.Tag;
import com.petstore.api.testdata.PetTestDataGenerator;
import com.petstore.api.utils.PetApiHelper;

import io.qameta.allure.Issue;

public class UpdatePetTest extends TestBase {

    private long id;
    private Pet toCreate;

    @BeforeClass(alwaysRun = true)
    public void createPet() {
        toCreate = PetTestDataGenerator.generateValidPet();
        id = PetApiHelper.postPet(petApi, toCreate, 200).getId();
    }

    @Test(groups = { "smoke", "update_existing_pet_1" })
    public void update_name_of_pet_with_all_other_valid_values() {
        String updatedName = "Updated";
        Pet toUpdate = new Pet(id, toCreate.getCategory(), updatedName, toCreate.getPhotoUrls(), toCreate.getTags(),
                toCreate.getStatus());
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getName()).isEqualTo(updatedName);
    }

    @Test(groups = { "smoke", "update_existing_pet_2" })
    public void update_photoUrls_of_pet_with_all_other_valid_values() {
        List<String> updatedPhotoUrl = List.of("https://updated.com/photo3.jpg");
        Pet toUpdate = new Pet(id, toCreate.getCategory(), toCreate.getName(), updatedPhotoUrl, toCreate.getTags(),
                toCreate.getStatus());
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getPhotoUrls()).isEqualTo(updatedPhotoUrl);
    }

    @Test(groups = { "smoke", "update_existing_pet_3" })
    public void update_id_of_pet_with_all_other_valid_values() {
        long updatedId = 454352435L;
        Pet toUpdate = new Pet(updatedId, toCreate.getCategory(), toCreate.getName(), toCreate.getPhotoUrls(),
                toCreate.getTags(), toCreate.getStatus());
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getId()).isEqualTo(updatedId);
    }

    @Test(groups = { "smoke", "update_existing_pet_4" })
    public void update_pet_without_id() {
        Pet toUpdate = new Pet(toCreate.getCategory(), toCreate.getName(), toCreate.getPhotoUrls(), toCreate.getTags(),
                toCreate.getStatus());
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getId()).isNotEqualTo(id);
    }

    @Test(groups = { "smoke", "update_existing_pet_5" })
    public void update_categoryId_of_pet_with_all_other_valid_values() {
        long categoryId = 348435L;
        Pet toUpdate = new Pet(id, new Category(categoryId, toCreate.getCategory().getName()), toCreate.getName(),
                toCreate.getPhotoUrls(), toCreate.getTags(), toCreate.getStatus());
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getCategory().getId()).isEqualTo(categoryId);
    }

    @Test(groups = { "smoke", "update_existing_pet_6" })
    public void update_categoryName_of_pet_with_all_other_valid_values() {
        String updatedCategoryName = "updatedCategoryName";
        Pet toUpdate = new Pet(id, new Category(toCreate.getCategory().getId(), updatedCategoryName),
                toCreate.getName(), toCreate.getPhotoUrls(), toCreate.getTags(), toCreate.getStatus());
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getCategory().getName()).isEqualTo(updatedCategoryName);
    }

    @Test(groups = { "smoke", "update_existing_pet_7" })
    public void update_tagId_of_pet_with_all_other_valid_values() {
        long tagId = 348435L;
        Pet toUpdate = new Pet(id, toCreate.getCategory(), toCreate.getName(), toCreate.getPhotoUrls(),
                List.of(new Tag(tagId, toCreate.getTags().get(0).getName())), toCreate.getStatus());
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getTags().get(0).getId()).isEqualTo(tagId);

    }

    @Test(groups = { "smoke", "update_existing_pet_8" })
    public void update_tagName_of_pet_with_all_other_valid_values() {
        String updatedTagName = "updatedTagName";
        Pet toUpdate = new Pet(id, toCreate.getCategory(), toCreate.getName(), toCreate.getPhotoUrls(),
                List.of(new Tag(toCreate.getTags().get(0).getId(), updatedTagName)), toCreate.getStatus());
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getTags().get(0).getName()).isEqualTo(updatedTagName);
    }

    @Test(groups = { "smoke", "update_existing_pet_9" })
    public void update_status_of_pet_with_other_required_values() {
        String updatedStatus = "sold";
        Pet toUpdate = new Pet(id, toCreate.getName(), toCreate.getPhotoUrls(), updatedStatus);
        Pet putRes = PetApiHelper.putPet(petApi, toUpdate, 200);

        Assertions.assertThat(putRes.getStatus()).isEqualTo(updatedStatus);
    }

    @Test(groups = { "smoke", "update_existing_pet_11" ,"defect" },enabled=false)
    @Issue("bug_pet_api_0001: Should return 401 but currently returns 200")
    public void update_a_pet_without_apiKey() {
        Pet toUpdate = new Pet(id, toCreate.getCategory(), toCreate.getName(), toCreate.getPhotoUrls(),
                toCreate.getTags(), toCreate.getStatus());
        PetApi petApiNoAuth = newPetApiWithoutApiKey();
        PetApiHelper.putPetExpecting(petApiNoAuth, toUpdate, 401);
    }

    @Test(groups = { "smoke","update_existing_pet_12" ,"defect"},enabled=false)
    @Issue("bug_pet_api_0002: Should return 405 but currently returns 200")
    public void add_a_pet_without_required_fields() {
        Pet toUpdate = new Pet(id, toCreate.getCategory(), toCreate.getTags(), toCreate.getStatus());
        PetApiHelper.putPet(petApi, toUpdate, 405);
    }

    @Test(groups = { "smoke","update_existing_pet_13" ,"defect" },enabled=false)
    @Issue("bug_pet_api_0003: Should return 400 but currently returns 200")
    public void add_a_pet_with_invalid_value_in_status() {
        Pet toUpdate = new Pet(id, toCreate.getCategory(), toCreate.getName(), toCreate.getPhotoUrls(),
                toCreate.getTags(), "unsold");
        PetApiHelper.putPet(petApi, toUpdate, 400);
    }

    @Test(groups = { "smoke","update_existing_pet_14" ,"defect" },enabled=false)
    @Issue("bug_pet_api_0006: Should return 404 but currently returns 200")
    public void update_non_existent_pet_returns_404() {
        long nonExistentId = -9876543210123L;
        Pet toUpdate = new Pet(nonExistentId, toCreate.getCategory(), toCreate.getName(), toCreate.getPhotoUrls(),
                toCreate.getTags(), toCreate.getStatus());
        PetApiHelper.putPet(petApi, toUpdate, 404);
    }

    
}
