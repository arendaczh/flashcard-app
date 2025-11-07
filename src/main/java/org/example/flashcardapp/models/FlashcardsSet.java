package org.example.flashcardapp.models;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Iterator;

public class FlashcardsSet implements FlashcardsContainer {
    private final ArrayList<Flashcard> flashcards;
    private String name;

    public FlashcardsSet(String name) {
        this.name = name;
        this.flashcards = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public ArrayList<Flashcard> getFlashcards() {
        return flashcards;
    }

    public void addQuestion(Flashcard question) {
        flashcards.add(question);
    }

    public boolean removeQuestion(Flashcard question) {
        return flashcards.remove(question);
    }

    @NotNull
    @Override
    public Iterator<Flashcard> iterator() {
        return flashcards.iterator();
    }
}
