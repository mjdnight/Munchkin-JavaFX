package it.unibo.munchkin;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Main JavaFX application class for Munchkin.
 */
public final class MunchkinApp extends Application {

    private static final int INITIAL_WIDTH = 800;
    private static final int INITIAL_HEIGHT = 600;

    @Override
    public void start(final Stage primaryStage) {
        final var root = new StackPane(new Label("Munchkin-JavaFX setup completato!"));
        primaryStage.setTitle("Munchkin-JavaFX");
        primaryStage.setScene(new Scene(root, INITIAL_WIDTH, INITIAL_HEIGHT));
        primaryStage.show();
    }
}
