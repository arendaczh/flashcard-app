package org.example.flashcardapp.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class StartController {
    public Button startButton;

    @FXML
    public void initialize() {
        startButton.setOnMouseEntered(e -> applyHoverStyle(startButton));
        startButton.setOnMouseExited(e -> resetStyle(startButton));
    }

    @FXML
    public void onStartButtonClick(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        SceneSwitcher.switchScene(stage, "/org/example/flashcardapp/main-view.fxml", "Main View");
    }

    @FXML
    private void applyHoverStyle(Button button) {
        button.setStyle(
                "-fx-font-size: 37px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #8A2BE2; " +
                "-fx-background-color: #cfc8c8;" +
                "-fx-padding: 15px 30px; " +
                "-fx-background-radius: 25px; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0); " +
                "-fx-cursor: hand;");
    }

    @FXML
    private void resetStyle(Button button) {
        button.setStyle(
                "-fx-font-size: 37px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #8A2BE2; " +
                "-fx-background-color: white;" +
                "-fx-padding: 15px 30px; " +
                "-fx-background-radius: 25px; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0); " +
                "-fx-cursor: hand;");
    }


}