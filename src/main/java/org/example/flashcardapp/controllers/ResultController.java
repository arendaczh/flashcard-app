package org.example.flashcardapp.controllers;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;

public class ResultController {
    private int questionCtr;
    private int answerCtr;

    @FXML
    private VBox backgroundContainer;

    public void setNumbers(int answerCtr, int questionCtr) {
        this.questionCtr = questionCtr;
        this.answerCtr = answerCtr;
        drawResultsGraph();
    }

    private void drawResultsGraph() {
        double width = 700;
        double height = 80;
        double percentage = (double) answerCtr / questionCtr;
        double filledWidth = width * percentage;

        /* Create a graph */
        Canvas canvas = new Canvas(width, height + 150);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.web("rgb(199, 205, 214)"));
        gc.fillRoundRect(0, 80, width, height, 20, 20);

        gc.setFill(Color.web("rgba(76,175,80,0.8))"));
        gc.fillRoundRect(0, 80, filledWidth, height, 20, 20);

        gc.setStroke(Color.web("#521554"));
        gc.setLineWidth(4);
        gc.strokeRoundRect(0, 80, width, height, 20, 20);


        /* Lists of messages for user based on their score */
        ArrayList<String> messages = new ArrayList<>();
        Collections.addAll(messages,
                "You absolutely suck!", //0-0.1
                "You suck!", //0.1 - 0.2
                "You can do better.", //0.2 - 0.3
                "Try harder!", //0.3 - 0.4
                "Below average.", //0.4 - 0.5
                "Could be worse.", //0.5-0.6
                "Not that bad.", //0.6-0.7
                "You're getting there!", //0.7-0.8
                "Pretty good, actually.", //0.8-0.9
                "You can go to sleep now.", //0.9-1
                "Nice, perfect score!" //0.1
        );

        int index = (int) (percentage * 10);

        /* Display the message */
        Text title = new Text(messages.get(index));
        title.setFont(new Font("Arial Bold", 50));
        title.setFill(Color.WHITE);

        /* Display the score */
        String scoreText = String.format("Score: %d / %d", answerCtr, questionCtr);
        Text scoreDisplay = new Text(scoreText);
        scoreDisplay.setFont(new Font("Arial Bold", 40));
        scoreDisplay.setFill(Color.LIGHTGRAY);

        backgroundContainer.getChildren().addAll(title, scoreDisplay, canvas);
        StackPane.setAlignment(title, javafx.geometry.Pos.TOP_CENTER);
        StackPane.setAlignment(scoreDisplay, javafx.geometry.Pos.CENTER);
        StackPane.setAlignment(canvas, javafx.geometry.Pos.BOTTOM_CENTER);

        backgroundContainer.setOnMouseClicked(this::goToMainPage);
    }

    private void goToMainPage(MouseEvent event) {
        try {
            Stage stage = (Stage) backgroundContainer.getScene().getWindow();
            SceneSwitcher.switchScene(stage, "/org/example/flashcardapp/main-view.fxml", "FlashcardApp");
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
