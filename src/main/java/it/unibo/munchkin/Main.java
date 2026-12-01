package it.unibo.munchkin;

import javafx.application.Application;

/**
 * Application entry point wrapper required to package JavaFX in a fat-JAR.
 */
public final class Main {

    private Main() {
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        Application.launch(MunchkinApp.class, args);
    }
}
