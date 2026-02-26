package com.example.sample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(SampleApplication.class, args);
    }

    @Bean
    public org.springframework.boot.CommandLineRunner run(RecipeDataLoaderService loader) {
        return args -> {
            loader.loadRecipesFromFile();
        };
    }
}