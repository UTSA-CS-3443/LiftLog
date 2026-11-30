package edu.utsa.cs3443.liftlog.Controller;

import edu.utsa.cs3443.liftlog.model.Workout;
import edu.utsa.cs3443.liftlog.model.WorkoutManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;

public class HistoryController {

    @FXML
    private ListView<Workout> HistoryList;

    private WorkoutManager manager;
    private ObservableList<Workout> history;

    //global scope
    private static final DateTimeFormatter dateFormate = DateTimeFormatter.ofPattern("MMM d, yyyy");

    @FXML
    public void initialize() {
        manager = new WorkoutManager();
        try {
            manager.loadWorkouts();
        }catch(Exception e){
            System.out.println("Error loading workouts" + e.getMessage());
        }
        history = FXCollections.observableArrayList(manager.getWorkouts());
        history.sort(Comparator.comparing(Workout::getDate));
        HistoryList.setItems(history);
        Label placeholder = new Label("Oh NO! No workouts, yet!");
        placeholder.setStyle("-fx-text-fill:#b3b3b3");
        HistoryList.setPlaceholder(placeholder);
        HistoryList.setCellFactory(lv -> new WorkoutCell());
    }

    private class WorkoutCell extends javafx.scene.control.ListCell<Workout> {
        private final Circle circle = new Circle(25);
        private final ImageView dumbellIcon = new ImageView();
        private final StackPane iconPane = new StackPane(circle, dumbellIcon);
        private final Label nameLabel = new Label();
        private final Label descriptionLabel = new Label();
        private final VBox textBox = new VBox(2, nameLabel, descriptionLabel);
        private final Region space = new Region();
        private final Button editButton = new Button("Edit");
        private final Button deleteButton = new Button("Delete");
        private final HBox row = new HBox(2, iconPane, textBox, space, editButton, deleteButton);

        public WorkoutCell() {
            URL logo = HistoryController.class.getResource("/edu/utsa/cs3443/liftlog/images/logo.png");
            if (logo != null) {
                dumbellIcon.setImage(new Image(logo.toExternalForm()));
            }
            dumbellIcon.setFitWidth(25);
            dumbellIcon.setFitHeight(25);
            dumbellIcon.setPreserveRatio(true);

            HBox.setHgrow(space, Priority.ALWAYS);
            row.setAlignment(Pos.CENTER_LEFT);
            row.setPadding(new Insets(12, 20, 12, 20));
            row.setStyle("-fx-background-color: #242729; -fx-background-radius: 10;");
            nameLabel.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 20px;");
            descriptionLabel.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 15px;");
            editButton.setStyle("-fx-background-color: #121416; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
            deleteButton.setStyle("-fx-background-color: #C61A1A; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");

            deleteButton.setOnAction(e -> {
                Workout selectedWorkout = getItem();
                if (selectedWorkout != null) {
                    deleteConfirmation(selectedWorkout);
                }
            });

            editButton.setOnAction(e -> {
                Workout selectedWorkout = getItem();
                if (selectedWorkout != null) {
                    editScreen(selectedWorkout);
                }
            });
        }

        @Override
        protected void updateItem(Workout workout, boolean empty) {
            super.updateItem(workout, empty);
            if (empty || workout == null) {
                setText(null);
                setGraphic(null);
                return;
            }
            nameLabel.setText(workout.getWorkoutName());
            String dateText = (workout.getDate() != null) ? dateFormate.format(workout.getDate()) : "Unknown date";
            descriptionLabel.setText(dateText);
            setText(null);
            setGraphic(row);
        }

    }
    private void deleteConfirmation(Workout workout) {
        Stage deleteStage = new Stage();
        deleteStage.initOwner(HistoryList.getScene().getWindow());
        deleteStage.initModality(Modality.WINDOW_MODAL);
        deleteStage.initStyle(StageStyle.TRANSPARENT);

        final Button cancelButton = new Button("Cancel");
        final Button confirmDelete = new Button("Delete");

        HBox buttons = new HBox(10, cancelButton, confirmDelete);
        cancelButton.setStyle("-fx-cursor: hand;");
        confirmDelete.setStyle("-fx-cursor: hand;");
        VBox box = new VBox(15, buttons);
        box.setPadding(new Insets(20));
        box.setStyle("-fx-background-color: #242424;");

        cancelButton.setOnAction(e -> deleteStage.close());
        confirmDelete.setOnAction(e -> {
            try {
                manager.deleteWorkout(workout.getworkoutid());
                history.remove(workout);
            }catch(IOException e1) {
                System.out.println("Error deleting workout " + e1.getMessage());
            }
            deleteStage.close();
        });

        Scene scene = new Scene(box);
        scene.setFill(Color.TRANSPARENT);
        deleteStage.setScene(scene);
        deleteStage.showAndWait();
    }

    private void editScreen(Workout workout){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/edu/utsa/cs3443/liftlog/XML Files/EditWorkout.fxml"));
            Parent screen = loader.load();
            EditWorkoutController controller = loader.getController();
            controller.setWorkout(workout);
            BorderPane root = (BorderPane) HistoryList.getScene().getRoot();
            root.setCenter(screen);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}

