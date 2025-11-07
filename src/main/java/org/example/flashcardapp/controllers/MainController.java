package org.example.flashcardapp.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.example.flashcardapp.database.DatabaseDAO;

import java.io.IOException;
import java.util.List;

public class MainController {
    public VBox backgroundContainer;

    @FXML
    private GridPane gridPane;

    private void loadSetBoxes() {
        //Load the view
        VBox createBox = createFirstBox();
        gridPane.add(createBox, 0, 1);

        DatabaseDAO databaseDAO = new DatabaseDAO();
        List<String> sets = databaseDAO.getAllDatasets();
        int row = 1, col = 1;

        for (String setName : sets) {
            VBox vBox = createSetBox(setName);
            gridPane.add(vBox, col, row);
            ++col;
            if (col >= 3) {
                col = 0;
                ++row;
            }
        }

        // Set some params to make boxes fit the app window
        double minHeight = 90 * (row + 1);
        gridPane.setMinHeight(minHeight);
        gridPane.setPrefHeight(minHeight);

        backgroundContainer.minHeightProperty().bind(gridPane.heightProperty().add(400));
        backgroundContainer.prefHeightProperty().bind(gridPane.heightProperty().add(400));
    }

    @FXML
    public void initialize() {
        loadSetBoxes();
    }

    @FXML
    private VBox createFirstBox() {
        /* Create and style a box*/
        VBox setBox = new VBox();
        setBox.setAlignment(Pos.CENTER);
        setBox.setPrefWidth(336);
        setBox.setMaxWidth(336);
        setBox.setMinWidth(336);
        setBox.setPrefHeight(Region.USE_COMPUTED_SIZE);
        setBox.setStyle(
                "-fx-background-color: BFB9C399;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-border-width: 2px;" +
                "-fx-border-color: #600e88;" +
                "-fx-padding: 15px;" +
                "-fx-cursor: hand;" +
                "-fx-spacing: 10px;");

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(138, 43, 226, 0.6)); // Soft Blue Violet Glow
        shadow.setRadius(10);
        shadow.setSpread(0.3);
        setBox.setEffect(shadow);

        setBox.setOnMouseEntered(e -> applyHoverStyle(setBox));
        setBox.setOnMouseExited(e -> resetStyle(setBox));
        setBox.setOnMouseClicked(event -> {
            try {
                handleCreateNewSet(event);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        /* Create and style label*/
        Label label = new Label("Create a new set");
        label.setStyle(
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;");
        label.setWrapText(true);
        label.setMinHeight(100);
        label.setAlignment(Pos.CENTER);
        label.setMaxWidth(310);

        setBox.getChildren().add(label);
        return setBox;

    }

    @FXML
    private VBox createSetBox(String setName) {
        /* Create a box for containing a flashcard set*/
        VBox setBox = new VBox();
        setBox.setAlignment(Pos.CENTER);
        setBox.setPrefWidth(336);
        setBox.setMaxWidth(336);
        setBox.setMinWidth(336);
        setBox.setPrefHeight(Region.USE_COMPUTED_SIZE);

        setBox.setStyle(
                "-fx-background-color: BFB9C399;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-border-width: 2px;" +
                "-fx-border-color: #600e88;" +
                "-fx-padding: 15px;" +
                "-fx-cursor: hand;" +
                "-fx-spacing: 10px;");

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(138, 43, 226, 0.6)); // Soft Blue Violet Glow
        shadow.setRadius(10);
        shadow.setSpread(0.3);
        setBox.setEffect(shadow);

        setBox.setOnMouseEntered(e -> applyHoverStyle(setBox));
        setBox.setOnMouseExited(e -> resetStyle(setBox));
        setBox.setOnMouseClicked(event -> {
            if (!event.isConsumed()) {
                try {
                    handleReviewSet(event, setName);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        HBox contentContainer = new HBox();
        contentContainer.setAlignment(Pos.CENTER);
        contentContainer.setSpacing(10);

        /* Style and create a new label */
        Label label = new Label(setName);
        label.setStyle(
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: white;");
        label.setWrapText(true);
        label.setMinHeight(100);
        label.setAlignment(Pos.CENTER);
        label.setMaxWidth(310);

        /* Create and style delete button*/
        Button deleteButton = new Button("Delete");
        deleteButton.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-text-fill: white;" +
                "-fx-cursor: hand;" +
                "-fx-background-color: #cc3232;" +
                "-fx-background-radius: 15px;");
        deleteButton.setOnMouseClicked(e -> handleDeleteSet(setName));

        HBox deleteContainer = new HBox();
        deleteContainer.setAlignment(Pos.BOTTOM_RIGHT);
        deleteContainer.getChildren().add(deleteButton);

        setBox.getChildren().addAll(contentContainer, deleteContainer);

        contentContainer.getChildren().add(label);

        return setBox;
    }

    private void handleDeleteSet(String setName) {
        DatabaseDAO databaseDAO = new DatabaseDAO();
        databaseDAO.deleteDataset(setName);

        gridPane.getChildren().clear();

        loadSetBoxes();
    }

    @FXML
    private void applyHoverStyle(VBox setBox) {
        setBox.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #7B1FA2, #BA55D3);" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-border-width: 2px;" +
                "-fx-border-color: #6A1B9A;" +
                "-fx-padding: 15px;" +
                "-fx-cursor: hand;");
    }

    @FXML
    private void resetStyle(VBox setBox) {
        setBox.setStyle(
                "-fx-background-color: #BFB9C399;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-border-width: 2px;" +
                "-fx-border-color: #600e88;" +
                "-fx-padding: 15px;" +
                "-fx-cursor: hand;");
    }

    @FXML
    private void handleReviewSet(MouseEvent event, String name) throws IOException {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        SceneSwitcher.switchScene(stage, "/org/example/flashcardapp/review-set-view.fxml", "Review: " + name);
    }

    @FXML
    private void handleCreateNewSet(MouseEvent event) throws IOException {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        SceneSwitcher.switchScene(stage, "/org/example/flashcardapp/create-set-view.fxml", "Create New Set View");
    }
}