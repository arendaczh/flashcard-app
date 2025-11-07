package org.example.flashcardapp.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.flashcardapp.database.DatabaseDAO;
import org.example.flashcardapp.exceptions.ViolationOfUniqueKeyConstraint;
import org.example.flashcardapp.models.Flashcard;
import org.example.flashcardapp.models.FlashcardsContainer;
import org.example.flashcardapp.models.FlashcardsSet;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

public class CreateSetController {

    @FXML
    private TextField setNameField;

    @FXML
    private VBox flashcardContainer;

    @FXML
    public void initialize() {
        VBox flashcardForm = new VBox(10);
        flashcardForm.setAlignment(Pos.TOP_CENTER);

        /* Create new VBox with fields for:
         * - definition
         * - question
         * - button "add a new flashcard"
         */
        createNewFlashcardSpace(flashcardForm);
        flashcardContainer.getChildren().add(flashcardForm);

        Button addButton = new Button("Add a new flashcard");
        addButton.setOnAction(e -> onAddSetClicked());

        resetStyleAdd(addButton);
        addButton.setOnMouseEntered(e -> applyHoverStyleAdd(addButton));
        addButton.setOnMouseExited(e -> resetStyleAdd(addButton));

        HBox addButtonContainer = new HBox(20);
        addButtonContainer.setAlignment(Pos.CENTER);
        addButtonContainer.getChildren().addAll(addButton);

        flashcardContainer.getChildren().add(addButtonContainer);

        /* Add save and cancel buttons*/
        Button saveSetButton = getSaveButton();
        Button cancelButton = getCancelButton();

        HBox buttonContainer = new HBox(20);
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.getChildren().addAll(saveSetButton, cancelButton);

        flashcardContainer.getChildren().add(buttonContainer);

    }

    @NotNull
    private Button getCancelButton() {
        Button cancelButton = new Button("Cancel");
        resetStyleCancel(cancelButton);
        cancelButton.setOnAction(e -> {
            try {
                onGoToMainView(e);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        cancelButton.setOnMouseEntered(e -> applyHoverStyleCancel(cancelButton));
        cancelButton.setOnMouseExited(e -> resetStyleCancel(cancelButton));
        return cancelButton;
    }

    @NotNull
    private Button getSaveButton() {
        Button saveSetButton = new Button("Save Set");
        resetStyleSave(saveSetButton);
        saveSetButton.setOnAction(e -> {
            try {
                onSaveSetClicked(e);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        saveSetButton.setOnMouseEntered(e -> applyHoverStyleSave(saveSetButton));
        saveSetButton.setOnMouseExited(e -> resetStyleSave(saveSetButton));
        return saveSetButton;
    }

    private void createNewFlashcardSpace(VBox flashcardForm) {
        HBox pairContainer = new HBox(10);
        pairContainer.setAlignment(Pos.CENTER);

        VBox fieldsContainer = new VBox(5);

        // Term
        TextField termField = new TextField();
        termField.setPromptText("Enter term");
        termField.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-background-color: rgba(255,255,255,0.2); " +
                        "-fx-text-fill: white; " +
                        "-fx-prompt-text-fill: white; " +
                        "-fx-background-radius: 15; " +
                        "-fx-padding: 8; " +
                        "-fx-pref-width: 600; " +
                        "-fx-max-width: 1000; " +
                        "-fx-alignment: CENTER_LEFT;"
        );

        //Definition
        TextField definitionField = new TextField();
        definitionField.setPromptText("Enter definition");
        definitionField.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-background-color: rgba(255,255,255,0.2); " +
                        "-fx-text-fill: white; " +
                        "-fx-prompt-text-fill: white; " +
                        "-fx-background-radius: 15; " +
                        "-fx-padding: 8; " +
                        "-fx-pref-width: 600; " +
                        "-fx-max-width: 1000; " +
                        "-fx-alignment: CENTER_LEFT;"
        );

        fieldsContainer.getChildren().addAll(termField, definitionField);

        //Delete button
        Button deleteButton = new Button("Delete");
        deleteButton.setStyle(
                "-fx-background-color: #e74c3c;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 5;" +
                        "-fx-padding: 4 8 4 8;"
        );

        deleteButton.setOnAction(e -> flashcardForm.getChildren().remove(pairContainer));

        pairContainer.getChildren().addAll(fieldsContainer, deleteButton);
        flashcardForm.getChildren().add(pairContainer);
    }

    @FXML
    private void onAddSetClicked() {
        VBox newFlashcardForm = new VBox(10);
        newFlashcardForm.setAlignment(Pos.TOP_CENTER);
        createNewFlashcardSpace(newFlashcardForm);

        flashcardContainer.getChildren().add(flashcardContainer.getChildren().size() - 2, newFlashcardForm);
    }

    @FXML
    public void onSaveSetClicked(ActionEvent event) throws IOException {

        //check if the name is valid
        String setName = setNameField.getText();
        if (setName == null || setName.trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Unable to save the Flashcard Set");
            alert.setContentText("Please enter a valid set name.");
            alert.showAndWait();
            return;
        }

        FlashcardsContainer flashcards = new FlashcardsSet(setName);
        String definition = null;
        String answer = null;

        for (javafx.scene.Node node : flashcardContainer.getChildren()) {
            if (!(node instanceof VBox flashcardForm)) continue;

            for (javafx.scene.Node childNode : flashcardForm.getChildren()) {
                if (!(childNode instanceof Parent)) continue;

                for (javafx.scene.Node nestedNode : ((Parent) childNode).getChildrenUnmodifiable()) {
                    if (!(nestedNode instanceof VBox)) continue;

                    for (javafx.scene.Node nestedChild : ((Parent) nestedNode).getChildrenUnmodifiable()) {
                        if (!(nestedChild instanceof TextField textField)) continue;

                        if (textField.getPromptText().equals("Enter term")) {
                            definition = textField.getText();
                            if (definition.trim().isEmpty()) {
                                definition = null;
                            }
                        } else if (textField.getPromptText().equals("Enter definition")) {
                            answer = textField.getText();
                            if (answer.trim().isEmpty()) {
                                answer = null;
                            }
                        }

                        /* If both definition and answer are found, create a Flashcard */
                        if (definition != null && answer != null) {
                            System.out.println("Definition: " + definition + " Answer: " + answer);
                            Flashcard flashcard = new Flashcard(definition, answer);
                            flashcards.addQuestion(flashcard);
                            definition = null;
                            answer = null;
                        }
                    }
                }
            }
        }

        /* Save only valid flashcards, so check if there are any */
        if (flashcards.getFlashcards().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error: Empty Flashcard Set");
            alert.setHeaderText("Unable to Save Flashcard Set");
            alert.setContentText("The flashcard set cannot be saved because it contains no valid flashcards.");
            alert.showAndWait();
            return;
        }

        DatabaseDAO dao = new DatabaseDAO();

        /* Try saving the Flashcard Set and check for name duplications */
        try {
            dao.addDataset(flashcards);
        } catch (ViolationOfUniqueKeyConstraint e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error: Duplicate Flashcard Set");
            alert.setHeaderText("Unable to Save Flashcard Set");
            alert.setContentText("The flashcard set already exists.");
            alert.showAndWait();
            return;
        }

        /* Go back to the main page*/
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        SceneSwitcher.switchScene(stage, "/org/example/flashcardapp/main-view.fxml", "Main View");
    }

    @FXML
    public void onGoToMainView(ActionEvent event) throws IOException {
        /* Make sure that the user doesn't want to save the set*/
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Are you sure?");
        alert.setContentText("Your changes won't be saved.");

        ButtonType result = alert.showAndWait().orElse(ButtonType.CANCEL);

        if (result == ButtonType.OK) {
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            SceneSwitcher.switchScene(stage, "/org/example/flashcardapp/main-view.fxml", "Main View");
        }

    }

    /**
     * Define button styles
     */

    @FXML
    private void applyHoverStyleSave(Button button) {
        button.setStyle(
                "-fx-background-color: rgb(138,43,226);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 20;");
    }

    @FXML
    private void resetStyleSave(Button button) {
        button.setStyle(
                "-fx-background-color: rgba(138,43,226,0.6);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 20;");
    }

    @FXML
    private void applyHoverStyleAdd(Button button) {
        button.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold; " +
                        "-fx-text-fill: #8A2BE2; " +
                        "-fx-background-color: rgba(255,255,255,0.5); -fx-padding: 10px 20px; " +
                        "-fx-background-radius: 20px; " +
                        "-fx-cursor: hand;");
    }

    @FXML
    private void resetStyleAdd(Button button) {
        button.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #8A2BE2; " +
                        "-fx-background-color: rgba(255,255,255,0.7);" +
                        "-fx-padding: 10px 20px; " +
                        "-fx-background-radius: 20px; " +
                        "-fx-cursor: hand;");
    }

    @FXML
    private void applyHoverStyleCancel(Button button) {
        button.setStyle(
                "-fx-background-color: rgba(218,112,214,0.6);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 20;");
    }

    @FXML
    private void resetStyleCancel(Button button) {
        button.setStyle(
                "-fx-background-color: #DA70D6;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 20;");
    }

}
