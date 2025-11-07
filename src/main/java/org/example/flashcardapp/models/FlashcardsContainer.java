package org.example.flashcardapp.models;

import java.util.ArrayList;

public interface FlashcardsContainer extends Iterable<Flashcard> {
    //Get name of the flashcard set
    String getName();

    //Get all flashcards that the set consists of
    ArrayList<Flashcard> getFlashcards();

    // Add a question to the dataset
    void addQuestion(Flashcard question);

    // Delete a question for the dataset
    boolean removeQuestion(Flashcard question);
}
