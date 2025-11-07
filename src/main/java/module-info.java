module org.example.flashcardapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires annotations;
    requires java.sql;
    requires org.postgresql.jdbc;

    opens org.example.flashcardapp to javafx.fxml;
    exports org.example.flashcardapp;
    exports org.example.flashcardapp.controllers;
    opens org.example.flashcardapp.controllers to javafx.fxml;
}