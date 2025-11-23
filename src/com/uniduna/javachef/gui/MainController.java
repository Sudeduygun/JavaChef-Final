package com.uniduna.javachef.gui;

import com.uniduna.javachef.data.Recipe;
import com.uniduna.javachef.data.RecipeManager;
import com.uniduna.javachef.network.NetworkClient;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.Arrays;

public class MainController {

    @FXML private ListView<Recipe> recipeList;
    @FXML private TextField nameInput;
    @FXML private TextField ingredientsInput;
    @FXML private TextField timeInput;
    @FXML private Label statusLabel;

    private RecipeManager manager;
    private NetworkClient networkClient;

    public void initialize() {
        manager = new RecipeManager();
        networkClient = new NetworkClient();
        refreshList();
    }

    @FXML
    protected void onAddClick() {
        try {
            String name = nameInput.getText();
            String ingrRaw = ingredientsInput.getText();
            int time = Integer.parseInt(timeInput.getText());

            ArrayList<String> ingredients = new ArrayList<>(Arrays.asList(ingrRaw.split(",")));

            Recipe newRecipe = new Recipe(name, ingredients, time);
            manager.addRecipe(newRecipe);

            refreshList();
            statusLabel.setText("Status: New recipe added!");
            clearInputs();
        } catch (Exception e) {
            statusLabel.setText("Error: Please enter correct information (Time must be a number).");
        }
    }

    @FXML
    protected void onDeleteClick() {
        Recipe selected = recipeList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            manager.deleteRecipe(selected);
            refreshList();
            statusLabel.setText("Status: Recipe deleted.");
        } else {
            statusLabel.setText("Warning: Select a recipe from the list to delete.");
        }
    }

    @FXML
    protected void onNetworkClick() {
        String message = networkClient.getDailySpecial();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Message from Server");
        alert.setHeaderText("Network Connection Successful!");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void refreshList() {
        recipeList.setItems(FXCollections.observableArrayList(manager.getRecipes()));
    }

    private void clearInputs() {
        nameInput.clear();
        ingredientsInput.clear();
        timeInput.clear();
    }
}