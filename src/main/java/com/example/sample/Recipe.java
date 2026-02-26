package com.example.sample;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@JsonPropertyOrder({"id", "title", "cuisine", "rating", "prep_time", "cook_time", "total_time", "description", "ingredients", "instructions", "nutrients", "serves", "url"})
@Entity
@Table(name = "recipes")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String cuisine;
    private Float rating;

    private Integer prep_time;
    private Integer cook_time;
    private Integer total_time;

    @Column(columnDefinition = "TEXT")
    private String description;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private JsonNode ingredients;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private JsonNode instructions;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private JsonNode nutrients;

    private String serves;
    private String url;

    // Getters & Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public Float getRating() { return rating; }
    public void setRating(Float rating) { this.rating = rating; }

    public Integer getPrep_time() { return prep_time; }
    public void setPrep_time(Integer prep_time) { this.prep_time = prep_time; }

    public Integer getCook_time() { return cook_time; }
    public void setCook_time(Integer cook_time) { this.cook_time = cook_time; }

    public Integer getTotal_time() { return total_time; }
    public void setTotal_time(Integer total_time) { this.total_time = total_time; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public JsonNode getIngredients() { return ingredients; }
    public void setIngredients(JsonNode ingredients) { this.ingredients = ingredients; }

    public JsonNode getInstructions() { return instructions; }
    public void setInstructions(JsonNode instructions) { this.instructions = instructions; }

    public JsonNode getNutrients() { return nutrients; }
    public void setNutrients(JsonNode nutrients) { this.nutrients = nutrients; }

    public String getServes() { return serves; }
    public void setServes(String serves) { this.serves = serves; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
}