package edu.utsa.cs3443.liftlog.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;

import edu.utsa.cs3443.liftlog.model.Utilities;

import java.io.IOException;

public class MainScreenController {

    Utilities util = new Utilities();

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


    @FXML
    public void setDefaultColors() {
        util.changeButtonColor(HomeButton, "#333333", "#b3b3b3");
        util.changeButtonColor(AddWorkoutButton, "#333333", "#b3b3b3");
        util.changeButtonColor(HistoryButton, "#333333", "#b3b3b3");
        util.changeButtonColor(SettingsButton, "#333333", "#b3b3b3");

        util.changeImage(HomeLogo, "HomeLogo.png");
        util.changeImage(AddWorkoutLogo, "AddWorkoutLogo.png");
        util.changeImage(WorkoutHistoryLogo, "HistoryLogo.png");
        util.changeImage(ConverterLogo, "ConverterLogo.png");
    }

    //Loads the home screen first when you open the program
    @FXML
    public void initialize(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/Home.fxml");
        util.changeButtonColor(HomeButton, "#22c55e", "black");
        util.changeImage(HomeLogo, "HomeLogoBlack.png");
    }

    @FXML
    private void onHomeClick(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/Home.fxml");
        util.changeButtonColor(HomeButton, "#22c55e", "black");
        util.changeImage(HomeLogo, "HomeLogoBlack.png");
    }

    @FXML
    private void onHistoryClick(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/History.fxml");
        util.changeButtonColor(HistoryButton, "#22c55e", "black");
        util.changeImage(WorkoutHistoryLogo, "HistoryLogoBlack.png");
    }
    @FXML
    private void onAddWorkoutClick(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/AddWorkout.fxml");
        util.changeButtonColor(AddWorkoutButton, "#22c55e", "black");
        util.changeImage(AddWorkoutLogo, "AddWorkoutLogoBlack.png");
    }

    @FXML
    private void onSettingsClick(){
        setDefaultColors();
        loadScene("/edu/utsa/cs3443/liftlog/XML Files/Converter.fxml");
        util.changeButtonColor(SettingsButton, "#22c55e", "black");
        util.changeImage(ConverterLogo, "ConverterLogoBlack.png");
    }
}
