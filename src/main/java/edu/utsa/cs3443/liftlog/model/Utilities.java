package edu.utsa.cs3443.liftlog.model;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

public class Utilities {

    public String getDate() {
        return formatDate(LocalDate.now());
    }

    public String formatDate(LocalDate date) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMM. d, yyyy", Locale.ENGLISH);

        return date.format(formatter);
    }

    public void changeImage(ImageView imageView, String fileName) {
        try {
            imageView.setImage(new Image(
                    Objects.requireNonNull(getClass().getResource("../images/" + fileName)).toExternalForm()
            ));
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void changeButtonColor(ToggleButton button, String color, String textColor) {
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-background-radius: 5;" +
                        "-fx-cursor: hand;" +
                        "-fx-text-fill: " + textColor + ";"
        );
    }

}
