package com.petstore.api.tests.pet;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

import com.petstore.api.base.TestBase;
import com.petstore.api.core.clients.PetApi;
import com.petstore.api.core.model.Pet;
import com.petstore.api.utils.PetApiHelper;

import io.qameta.allure.Issue;

public class FindPetByStatus extends TestBase {

    List<String> statuses = List.of("available", "pending", "sold");

    @Test(groups = {"smoke", "find_by_status_1"})
    public void retrieve_pets_by_available_status() {
        List<String> status = List.of(statuses.get(0));
        List<Pet> pets = PetApiHelper.getPetsByStatus(petApi, status, 200);
        Assertions.assertThat(pets).isNotNull();
        Assertions.assertThat(pets)
                .allSatisfy(p -> Assertions.assertThat(p.getStatus()).isEqualTo(status.get(0)));
    }

    @Test(groups = {"smoke", "find_by_status_2"})
    public void retrieve_pets_by_pending_status() {
        List<String> status = List.of(statuses.get(1));
        PetApi petApiNoAuth = newPetApiWithoutApiKey();
        List<Pet> pets = PetApiHelper.getPetsByStatus(petApiNoAuth, status, 200);

        Assertions.assertThat(pets).isNotNull();
        Assertions.assertThat(pets)
                .allSatisfy(p -> Assertions.assertThat(p.getStatus()).isEqualTo(status.get(0)));
    }

    @Test(groups = {"smoke", "find_by_status_3"})
    public void retrieve_pets_by_sold_status() {
        List<String> status = List.of(statuses.get(2));
        List<Pet> pets = PetApiHelper.getPetsByStatus(petApi, status, 200);
        Assertions.assertThat(pets).isNotNull();
        Assertions.assertThat(pets)
                .allSatisfy(p -> Assertions.assertThat(p.getStatus()).isEqualTo(status.get(0)));
    }

    @Test(groups = {"smoke",
        "find_by_status_4", "defect"}, enabled = false)
    @Issue("bug_pet_api_0007: Inconsistent behaviour,should return pets with all the statuses but currently returns only one status")
    public void retrieve_pets_by_multiple_valid_status() {
        List<Pet> pets = PetApiHelper.getPetsByStatus(petApi, statuses, 200);
        List<String> actualStatuses = pets.stream().map(Pet::getStatus).distinct().toList();
        Assertions.assertThat(actualStatuses).containsAll(statuses);
    }

    @Test(groups = {"smoke", "find_by_status_5", "defect"}, enabled = false)
    @Issue("bug_pet_api_0008: Should return 400 but currently returns 200")
    public void retrieve_pets_by_invalid_status() {
        List<String> status = List.of("invalid_status");
        PetApiHelper.getPetsByStatus(petApi, status, 400);
    }

}
