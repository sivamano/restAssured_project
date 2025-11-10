package com.petstore.api.tests.pet;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;
import org.assertj.core.api.Assertions;
import static org.awaitility.Awaitility.await;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.petstore.api.base.TestBase;
import com.petstore.api.core.clients.PetApi;
import com.petstore.api.core.model.ApiError;
import com.petstore.api.core.model.Pet;
import com.petstore.api.testdata.PetTestDataGenerator;
import com.petstore.api.utils.PetApiHelper;

public class GetPetById extends TestBase {

    private long id;
    private Pet toCreate;
    private AtomicReference<Pet> ref;

    @BeforeMethod()
    public void createPet() {
        toCreate = PetTestDataGenerator.generateValidPet();
        id = PetApiHelper.postPet(petApi, toCreate, 200).getId();
    }

    @Test(groups = { "smoke", "get_by_petId_1" })
    public void retreive_a_pet_by_valid_id() {
        ref = new AtomicReference<>();
        await().atMost(Duration.ofSeconds(60))
           .pollInterval(Duration.ofMillis(500))
           .ignoreExceptions()
           .untilAsserted(() -> {
               Pet p = PetApiHelper.getPet(petApi, id, 200);
               ref.set(p);
           });


        Pet getRes = ref.get();

        Assertions.assertThat(getRes.getId()).isEqualTo(id);
        Assertions.assertThat(getRes.getCategory().getId()).isEqualTo(toCreate.getCategory().getId());
        Assertions.assertThat(getRes.getCategory().getName()).isEqualTo(toCreate.getCategory().getName());
        Assertions.assertThat(getRes.getName()).isEqualTo(toCreate.getName());
        Assertions.assertThat(getRes.getPhotoUrls()).isEqualTo(toCreate.getPhotoUrls());
        Assertions.assertThat(getRes.getTags().get(0).getId()).isEqualTo(toCreate.getTags().get(0).getId());
        Assertions.assertThat(getRes.getTags().get(0).getName()).isEqualTo(toCreate.getTags().get(0).getName());
        Assertions.assertThat(getRes.getStatus()).isEqualTo(toCreate.getStatus());
    }

    @Test(groups = { "smoke", "get_by_petId_2" })
    public void get_pet_by_id_without_authentication() {
        ref = new AtomicReference<>();
        PetApi petApiNoAuth = newPetApiWithoutApiKey();
        await().atMost(Duration.ofSeconds(60))
           .pollInterval(Duration.ofMillis(500))
           .ignoreExceptions()
           .untilAsserted(() -> {
               Pet p = PetApiHelper.getPet(petApiNoAuth, id, 200);
               ref.set(p);
           });

        Pet getRes = ref.get();

        Assertions.assertThat(getRes.getId()).isEqualTo(id);
        Assertions.assertThat(getRes.getCategory().getId()).isEqualTo(toCreate.getCategory().getId());
        Assertions.assertThat(getRes.getCategory().getName()).isEqualTo(toCreate.getCategory().getName());
        Assertions.assertThat(getRes.getName()).isEqualTo(toCreate.getName());
        Assertions.assertThat(getRes.getPhotoUrls()).isEqualTo(toCreate.getPhotoUrls());
        Assertions.assertThat(getRes.getTags().get(0).getId()).isEqualTo(toCreate.getTags().get(0).getId());
        Assertions.assertThat(getRes.getTags().get(0).getName()).isEqualTo(toCreate.getTags().get(0).getName());
        Assertions.assertThat(getRes.getStatus()).isEqualTo(toCreate.getStatus());
    }

    @Test(groups = { "smoke", "get_by_petId_3" })
    public void retreive_a_pet_by_id_not_in_system() {
        ApiError invalidPetId = new ApiError(1, "error", "Pet not found");
        ApiError getRes = PetApiHelper.getPetError(petApi, -420, 404);

        Assertions.assertThat(getRes.getCode()).isEqualTo(invalidPetId.getCode());
        Assertions.assertThat(getRes.getType()).isEqualTo(invalidPetId.getType());
        Assertions.assertThat(getRes.getMessage()).isEqualTo(invalidPetId.getMessage());
    }
}
