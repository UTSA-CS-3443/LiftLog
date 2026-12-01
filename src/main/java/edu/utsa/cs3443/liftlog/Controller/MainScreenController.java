package edu.utsa.cs3443.liftlog.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.util.Set;

public class MainScreenController {

    @FXML
    private BorderPane rootWindow;
    @FXML
    private ToggleButton HomeButton;
    @FXML
    private ToggleButton AddWorkoutButton;
    @FXML
    private ToggleButton HistoryButton;
    @FXML
    private ToggleButton SettingsButton;
    @FXML
    private ImageView HomeLogo;
    @FXML
    private ImageView AddWorkoutLogo;
    @FXML
    private ImageView WorkoutHistoryLogo;
    @FXML
    private ImageView ConverterLogo;


    @FXML
    public void loadScene(String fileLocation){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fileLocation));
            Parent screen = loader.load();
            rootWindow.setCenter(screen);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void changeImage(ImageView imageView, String fileName) {
        imageView.setImage(new Image(
                getClass().getResource("../images/" + fileName).toExternalForm()
        ));
    }

    private void changeButtonColor(ToggleButton button, String color, String textColor) {
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-background-radius: 5;" +
                        "-fx-cursor: hand;" +
                        "-fx-text-fill: " + textColor + ";"
        );
    }

    @FXML
    public void setDefaultColors() {
        changeButtonColor(HomeButton, "#333333", "#b3b3b3");
        changeButtonColor(AddWorkoutButton, "#333333", "#b3b3b3");
        changeButtonColor(HistoryButton, "#333333", "#b3b3b3");
        changeButtonColor(SettingsButton, "#333333", "#b3b3b3");

        changeImage(HomeLogo, "HomeLogo.png");
        changeImage(AddWorkoutLogo, "AddWorkoutLogo.png");
        changeImage(WorkoutHistoryLogo, "HistoryLogo.png");
        changeImage(ConverterLogo, "ConverterLogo.png");
    }

    //Loads the home screen first when you open the program
    @FXML
    public void initialize(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/Home.fxml");
        changeButtonColor(HomeButton, "#22c55e", "black");
        changeImage(HomeLogo, "HomeLogoBlack.png");
    }

    @FXML
    private void onHomeClick(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/Home.fxml");
        changeButtonColor(HomeButton, "#22c55e", "black");
        changeImage(HomeLogo, "HomeLogoBlack.png");
    }

    @FXML
    private void onHistoryClick(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/History.fxml");
        changeButtonColor(HistoryButton, "#22c55e", "black");
        changeImage(WorkoutHistoryLogo, "HistoryLogoBlack.png");
    }
    @FXML
    private void onAddWorkoutClick(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/AddWorkout.fxml");
        changeButtonColor(AddWorkoutButton, "#22c55e", "black");
        changeImage(AddWorkoutLogo, "AddWorkoutLogoBlack.png");
    }

    @FXML
    private void onSettingsClick(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/Converter.fxml");
        changeButtonColor(SettingsButton, "#22c55e", "black");
        changeImage(ConverterLogo, "ConverterLogoBlack.png");
    }
}
