package edu.utsa.cs3443.liftlog;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LiftLogApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LiftLogApplication.class.getResource("XML Files/main-screen.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1100, 750);
        stage.setTitle("LiftLog");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    /*public static void main(String[] args) {
        launch();
    }*/
    public static class Launcher {
        public static void main(String[] args) {
            Application.launch(LiftLogApplication.class, args);
        }
    }
}