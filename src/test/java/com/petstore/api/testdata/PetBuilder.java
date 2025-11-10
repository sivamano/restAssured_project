package com.petstore.api.testdata;

import java.util.List;

import com.petstore.api.core.model.Pet;
import com.petstore.api.core.model.Pet.Category;
import com.petstore.api.core.model.Pet.Tag;

public class PetBuilder {

    private long id;
    private String name;
    private List<String> photoUrls;
    private Category category;
    private List<Tag> tags;
    private String status;

    public PetBuilder withId(long id) {
        this.id = id;
        return this;
    }

    public PetBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public PetBuilder withPhotoUrls(List<String> photoUrls) {
        this.photoUrls = photoUrls;
        return this;
    }

    public PetBuilder withCategory(Category category) {
        this.category = category;
        return this;
    }

    public PetBuilder withTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public PetBuilder withStatus(String status) {
        this.status = status;
        return this;
    }

    public Pet build() {
        return new Pet(id, category, name, photoUrls, tags, status);
    }
}

