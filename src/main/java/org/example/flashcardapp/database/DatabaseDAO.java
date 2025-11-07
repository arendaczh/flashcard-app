package org.example.flashcardapp.database;

import org.example.flashcardapp.exceptions.ViolationOfUniqueKeyConstraint;
import org.example.flashcardapp.models.Flashcard;
import org.example.flashcardapp.models.FlashcardsContainer;
import org.example.flashcardapp.models.FlashcardsSet;

import java.sql.*;
import java.util.ArrayList;

public class DatabaseDAO implements Dataset {
    private static Connection connection = null;

    public DatabaseDAO() {
        if (connection != null) {
            return;
        }

        /* Connect to the database*/
        String URL = "jdbc:postgresql://localhost:5432/myapp4";
        String USER = "myuser4";
        String PASSWORD = "silly_password";

        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Could not connect to database", e);
        }
    }

    @Override
    public ArrayList<String> getAllDatasets() {
        ArrayList<String> datasets = new ArrayList<>();

        String query = "SELECT * FROM datasets";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                datasets.add(name);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not get datasets", e);
        }

        return datasets;
    }

    public FlashcardsSet getSet(String name) {
        String query = "SELECT id, question, answer FROM flashcard_sets WHERE dataset_id = (SELECT id FROM datasets WHERE name = ?)";
        FlashcardsSet flashcardsSet = new FlashcardsSet(name);

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String question = resultSet.getString("question");
                String answer = resultSet.getString("answer");
                flashcardsSet.addQuestion(new Flashcard(question, answer));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Could not get flashcard set", e);
        }

        return flashcardsSet;
    }

    @Override
    public void addDataset(FlashcardsContainer flashcardsContainer) {
        String datasetQuery = "INSERT INTO datasets (name) VALUES (?)";
        String flashcardQuery = "INSERT INTO flashcard_sets (dataset_id, question, answer) VALUES (?, ?, ?)";

        try {
            PreparedStatement datasetStatement = connection.prepareStatement(datasetQuery, Statement.RETURN_GENERATED_KEYS);
            PreparedStatement flashcardStatement = connection.prepareStatement(flashcardQuery);

            datasetStatement.setString(1, flashcardsContainer.getName());
            datasetStatement.executeUpdate();

            ResultSet generatedKeys = datasetStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                int datasetId = generatedKeys.getInt(1);
                for (Flashcard flashcard : flashcardsContainer.getFlashcards()) {
                    flashcardStatement.setInt(1, datasetId);
                    flashcardStatement.setString(2, flashcard.getQuestion());
                    flashcardStatement.setString(3, flashcard.getAnswer());
                    flashcardStatement.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new ViolationOfUniqueKeyConstraint("");
        }

    }

    private int getDatasetId(String datasetName) {
        String query = "SELECT id FROM datasets WHERE name = ?";

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, datasetName);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("id");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Could not get dataset", e);
        }

        return -1;
    }

    @Override
    public void deleteDataset(String datasetName) {
        String deleteFlashcardsQuery = "DELETE FROM flashcard_sets WHERE dataset_id = ?";
        String deleteDatasetQuery = "DELETE FROM datasets WHERE id = ?";

        try {
            PreparedStatement deleteFlashcardsStmt = connection.prepareStatement(deleteFlashcardsQuery);
            PreparedStatement deleteDatasetStmt = connection.prepareStatement(deleteDatasetQuery);

            int datasetId = getDatasetId(datasetName);

            if (datasetId == -1) {
                System.err.println("Dataset not found: " + datasetName);
                return;
            }

            deleteFlashcardsStmt.setInt(1, datasetId);
            deleteFlashcardsStmt.executeUpdate();

            deleteDatasetStmt.setInt(1, datasetId);
            deleteDatasetStmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Could not delete dataset", e);
        }
    }

}
