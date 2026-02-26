package com.example.sample;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Iterator;

@Service
public class RecipeDataLoaderService {

    @Autowired
    private RecipeRepository repository;

    public void loadRecipesFromFile() throws Exception {

        repository.deleteAll(); // 🔥 Always reload clean

        ObjectMapper mapper = new ObjectMapper();

        InputStream inputStream =
                new ClassPathResource("recipes.json").getInputStream();

        JsonNode root = mapper.readTree(inputStream);

        Iterator<String> fieldNames = root.fieldNames();

        int count = 0;

        while (fieldNames.hasNext()) {

            String key = fieldNames.next();
            JsonNode node = root.get(key);

            Recipe recipe = new Recipe();

            recipe.setTitle(node.get("title").asText());
            recipe.setCuisine(node.get("cuisine").asText());
            recipe.setRating(node.has("rating") ? node.get("rating").floatValue() : null);
            recipe.setPrep_time(node.get("prep_time").asInt());
            recipe.setCook_time(node.get("cook_time").asInt());
            recipe.setTotal_time(recipe.getPrep_time() + recipe.getCook_time());

            recipe.setDescription(node.has("description") ? node.get("description").asText() : null);
            recipe.setServes(node.has("serves") ? node.get("serves").asText() : null);
            recipe.setUrl(node.has("URL") ? node.get("URL").asText() : null);

            recipe.setIngredients(node.get("ingredients"));
            recipe.setInstructions(node.get("instructions"));
            recipe.setNutrients(node.get("nutrients"));

            repository.save(recipe);
            count++;
        }

        System.out.println("🔥 Recipes Loaded Successfully! Total: " + count);
    }
}