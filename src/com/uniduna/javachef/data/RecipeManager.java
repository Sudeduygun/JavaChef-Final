package com.uniduna.javachef.data;

import java.io.*;
import java.util.ArrayList;

public class RecipeManager {
    private ArrayList<Recipe> recipes;
    private static final String FILE_NAME = "recipes.dat";

    public RecipeManager() {
        this.recipes = loadRecipes();
    }

    @SuppressWarnings("unchecked")
    private ArrayList<Recipe> loadRecipes() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<Recipe>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    public void saveRecipes() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(recipes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Recipe> getRecipes() {
        return recipes;
    }

    public void addRecipe(Recipe recipe) {
        recipes.add(recipe);
        saveRecipes();
    }

    public void deleteRecipe(Recipe recipe) {
        recipes.remove(recipe);
        saveRecipes();
    }
}