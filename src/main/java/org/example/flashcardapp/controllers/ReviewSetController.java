package org.example.flashcardapp.controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.flashcardapp.database.DatabaseDAO;
import org.example.flashcardapp.models.Flashcard;
import org.example.flashcardapp.models.FlashcardsContainer;

import java.io.IOException;
import java.util.ArrayList;

public class ReviewSetController {
    ArrayList<Flashcard> flashcards;
    int currentIndex;
    int result;

    @FXML
    private VBox backgroundContainer;

    public void initialize() {
        /* Load the title after the stage is fully loaded*/
        Platform.runLater(() -> {
            Scene scene = backgroundContainer.getScene();
            String title = "";
            if (scene != null) {
                Stage stage = (Stage) scene.getWindow();
                title = stage.getTitle();
                title = title.replaceFirst("Review: ", "");
            }

            DatabaseDAO dao = new DatabaseDAO();
            FlashcardsContainer flashcardSet = dao.getSet(title);
            flashcards = flashcardSet.getFlashcards();

            showNextFlashcard();
        });
    }

    private void showNextFlashcard() {
        /* Clear the previous view*/
        backgroundContainer.getChildren().clear();

        /* Title */
        Text title = new Text("FlashcardApp");
        title.setStyle(
                "-fx-font-size: 80px;" +
                "-fx-font-family: Arial;" +
                "-fx-fill: white;");
        backgroundContainer.getChildren().add(title);

        // Show the current flashcard
        Flashcard currentPair = flashcards.get(currentIndex);
        StackPane flashcardSquare = createFlashcardSquare(currentPair.getQuestion());

        // Click on the flashcard changes question to answer and vice versa
        flashcardSquare.setOnMouseClicked(e -> {
            Label label = (Label) flashcardSquare.getChildren().getFirst();
            if (label.getText().equals(currentPair.getQuestion())) {
                label.setText(currentPair.getAnswer());
            } else {
                label.setText(currentPair.getQuestion());
            }
        });

        backgroundContainer.getChildren().add(flashcardSquare);

        //Add correct, wrong, and go back buttons
        addResponseButtons();
    }

    private void addResponseButtons() {
        HBox buttonContainer = new HBox(20);
        buttonContainer.setAlignment(Pos.CENTER);

        //Add an okButton
        Button okButton = new Button("OK");
        resetStyleOk(okButton);

        okButton.setOnAction(e -> handleResponse(true));
        okButton.setOnMouseEntered(e -> applyHoverStyleOk(okButton));
        okButton.setOnMouseExited(e -> resetStyleOk(okButton));

        //Add a wrongButton
        Button wrongButton = new Button("WRONG");
        resetStyleWrong(wrongButton);

        wrongButton.setOnAction(e -> handleResponse(false));
        wrongButton.setOnMouseEntered(e -> applyHoverStyleWrong(wrongButton));
        wrongButton.setOnMouseExited(e -> resetStyleWrong(wrongButton));

        //Add a cancelButton
        Button cancelButton = new Button("CANCEL");
        resetStyleCancel(cancelButton);

        cancelButton.setOnMouseEntered(e -> applyHoverStyleCancel(cancelButton));
        cancelButton.setOnMouseExited(e -> resetStyleCancel(cancelButton));
        cancelButton.setOnMouseClicked(e -> {
            Stage stage = (Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow();
            try {
                SceneSwitcher.switchScene(stage, "/org/example/flashcardapp/main-view.fxml", "Main View");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        buttonContainer.getChildren().addAll(cancelButton, wrongButton, okButton);
        backgroundContainer.getChildren().add(buttonContainer);
    }

    private StackPane createFlashcardSquare(String text) {
        /* Create and style a flashcard rectangle */
        StackPane square = new StackPane();
        square.setStyle(
                "-fx-background-color: rgba(255,255,255,0.3); " +
                "-fx-background-radius: 15; " +
                "-fx-padding: 20; " +
                "-fx-pref-width: 500; " +
                "-fx-pref-height: 350;" +
                "-fx-cursor: hand;" +
                "-fx-max-width: 500;" +
                "-fx-max-height: 350;"
        );

        /* Create and style a label on the rectangle*/
        Label label = new Label(text);
        label.setStyle(
                "-fx-font-size: 24px; " +
                "-fx-text-fill: white; " +
                "-fx-alignment: CENTER;"
        );

        square.getChildren().add(label);
        return square;
    }

    private void handleResponse(boolean isCorrect) {
        /* Calculate the score*/
        if (isCorrect) {
            result++;
        }

        currentIndex++;
        if (currentIndex < flashcards.size()) {
            /* Show the next flashcard if there is any*/
            showNextFlashcard();
        } else {
            /* After the last flashcard load the result view and display the score*/
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/flashcardapp/result-view.fxml"));
                Parent root = loader.load();
                ResultController nextController = loader.getController();
                nextController.setNumbers(result, flashcards.size());

                Stage stage = (Stage) backgroundContainer.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Result");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    /** Define button styles*/

    @FXML
    private void applyHoverStyleCancel(Button button) {
        button.setStyle("-fx-background-color: #BFB9C399; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 20; -fx-padding: 10 20; ");
    }

    @FXML
    private void resetStyleCancel(Button button) {
        button.setStyle("-fx-background-color: #bfb9c3; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 20; -fx-padding: 10 20;");
    }

    @FXML
    private void resetStyleOk(Button okButton) {
        okButton.setStyle(
                "-fx-background-color: #4CAF50; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-background-radius: 20; " +
                "-fx-padding: 10 20;"
        );
    }

    @FXML
    private void applyHoverStyleOk(Button okButton) {
        okButton.setStyle(
                "-fx-background-color: rgba(76,175,80,0.8); " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-background-radius: 20; " +
                "-fx-padding: 10 20;"
        );
    }

    @FXML
    private void resetStyleWrong(Button wrongButton) {
        wrongButton.setStyle(
                "-fx-background-color: #e74c3c; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-background-radius: 20; " +
                "-fx-padding: 10 20;"
        );
    }

    @FXML
    private void applyHoverStyleWrong(Button wrongButton) {
        wrongButton.setStyle(
                "-fx-background-color: rgba(231,76,60,0.8); " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-background-radius: 20; " +
                "-fx-padding: 10 20;"
        );
    }

}
