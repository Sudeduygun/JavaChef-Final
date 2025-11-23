package com.uniduna.javachef.data;

import java.io.Serializable;
import java.util.ArrayList;

public class Recipe implements Serializable {
    private static final long serialVersionUID = 1L;

    private String title;
    private ArrayList<String> ingredients;
    private int prepTime;

    public Recipe(String title, ArrayList<String> ingredients, int prepTime) {
        this.title = title;
        this.ingredients = ingredients;
        this.prepTime = prepTime;
    }

    public String getTitle() {
        return title;
    }

    public ArrayList<String> getIngredients() {
        return ingredients;
    }

    public int getPrepTime() {
        return prepTime;
    }

    @Override
    public String toString() {
        return title + " (" + prepTime + " min)";
    }
}