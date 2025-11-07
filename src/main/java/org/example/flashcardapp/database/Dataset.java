package org.example.flashcardapp.database;

import org.example.flashcardapp.models.FlashcardsContainer;

import java.util.ArrayList;

public interface Dataset {
    // Get names of all the datasets in the database
    ArrayList<String> getAllDatasets();

    // Add a valid dataset
    void addDataset(FlashcardsContainer flashcardsContainer);

    // Delete a dataset from the database
    void deleteDataset(String datasetName);

}
