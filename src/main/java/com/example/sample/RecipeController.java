package com.example.sample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private RecipeRepository repository;

    @PostMapping
    public Recipe createRecipe(@RequestBody Recipe recipe) {

        if (recipe.getTitle() == null ||
            recipe.getCuisine() == null ||
            recipe.getPrep_time() == null ||
            recipe.getCook_time() == null) {

            throw new IllegalArgumentException(
                "title, cuisine, prep_time and cook_time are required"
            );
        }

        recipe.setTotal_time(
            recipe.getPrep_time() + recipe.getCook_time()
        );

        return repository.save(recipe);
    }

    @GetMapping
    public Map<String, List<Recipe>> getAllRecipes() {
        return Collections.singletonMap("data", repository.findAll());
    }

    @GetMapping("/top")
    public Map<String, List<Recipe>> getTopRecipes(
            @RequestParam(defaultValue = "5") int limit) {
        List<Recipe> topRecipes = repository.findAllByOrderByRatingDesc(
                PageRequest.of(0, limit));
        return Collections.singletonMap("data", topRecipes);
    }

    @GetMapping("/{id}")
    public Recipe getRecipeById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));
    }
}