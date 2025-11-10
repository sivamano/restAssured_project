package com.petstore.api.base;

import org.testng.annotations.BeforeClass;

import com.petstore.api.core.clients.PetApi;
import com.petstore.api.core.config.EnvBaseUrlLoader;
import com.petstore.api.core.http.RequestSpecFactory;

import io.restassured.specification.RequestSpecification;

public abstract class TestBase {
    protected String baseUrl;
    protected RequestSpecification spec;
    protected PetApi petApi;

    /**
     * Sets up the base URL and the PetApi instance.
     */
    @BeforeClass(alwaysRun = true)
    public void setUpBase() {
        String env = System.getProperty("env", "staging");
        baseUrl = EnvBaseUrlLoader.loadBaseUrl(env);
        spec = RequestSpecFactory.create(baseUrl,true);
        petApi = new PetApi(spec);
    }

    /**
     * Creates a new PetApi instance without the API key.
     * @return a PetApi instance
     */
    protected PetApi newPetApiWithoutApiKey() {
        return new PetApi(RequestSpecFactory.create(baseUrl, false));
    }
}


