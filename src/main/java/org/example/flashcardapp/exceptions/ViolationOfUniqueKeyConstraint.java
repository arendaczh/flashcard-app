package org.example.flashcardapp.exceptions;

public class ViolationOfUniqueKeyConstraint extends RuntimeException {
    public ViolationOfUniqueKeyConstraint(String message) {
        super(message);
    }
}
