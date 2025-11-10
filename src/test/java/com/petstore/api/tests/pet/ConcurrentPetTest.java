package com.petstore.api.tests.pet;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.petstore.api.base.TestBase;
import com.petstore.api.core.model.Pet;
import com.petstore.api.testdata.PetTestDataGenerator;
import com.petstore.api.utils.PetApiHelper;

public class ConcurrentPetTest extends TestBase {

    private long id;
    private Pet toCreate;

    @BeforeClass(alwaysRun = true)
    public void createPet() {
        toCreate = PetTestDataGenerator.generateValidPet();
        id = PetApiHelper.postPet(petApi, toCreate, 200).getId();
    }

    @Test(groups = { "smoke", "update_existing_pet_10" })
    public void multiple_updates_to_a_single_pet_at_same_time() throws InterruptedException {
        String updatedName = "Updated";
        int threadCount = 5;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(1);

        for (int i = 0; i < threadCount; i++) {
            int finalI = i;
            executor.submit(() -> {
                try {
                    Pet toUpdate = new Pet(id, updatedName+finalI, toCreate.getPhotoUrls());
                    latch.await();
                    PetApiHelper.putPet(petApi, toUpdate, 200);
                    System.out.println("Concurrent Update: Updated pet with id: " + id + " and name: " + updatedName+finalI);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        latch.countDown(); // Start all threads
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }

    @Test(groups = { "smoke", "delete_a_pet_2" })
    public void multiple_delete_request_to_a_single_petid_at_same_time() throws InterruptedException {
        int threadCount = 5;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(1);

        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                try {
                    latch.await();
                    int code = petApi.deletePet(id)
                            .extract().statusCode();
                    Assertions.assertThat(code).isIn(200, 404);
                    System.out.println("Concurrent Delete: Deleted pet with id: " + id + " and code: " + code);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        latch.countDown();
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }
}
