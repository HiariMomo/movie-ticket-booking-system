package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.common.CommonUtil;
import com.technortal.movieticketbookingsystemtechnortal.dao.MovieDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Movie;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javafx.stage.FileChooser;

import java.io.File;

public class MovieAddController {

    @FXML
    private TextArea descriptionField;

    @FXML
    private TextField durationField;

    @FXML
    private TextField genreField;

    @FXML
    private ImageView imageView;

    @FXML
    private DatePicker releaseDatePicker;

    @FXML
    private TextField titleField;

    private MovieDao movieDao = new MovieDao();
    private File selectedImageFile;

    @FXML
    void backBtnClicked(ActionEvent event) {
        CommonUtil.getPrimaryStage().setScene(
                new Scene(CommonUtil.loadFxmlLayout("admin-home.fxml"))
        );
    }

    @FXML
    void clearBtnClicked(ActionEvent event) {
        clearFields();
    }

    @FXML
    void insertBtnClicked(ActionEvent event) {

        // Check for empty fields
        if (titleField.getText().isEmpty() ||
                descriptionField.getText().isEmpty() ||
                genreField.getText().isEmpty() ||
                durationField.getText().isEmpty() ||
                releaseDatePicker.getValue() == null ||
                selectedImageFile == null) {

            // Show alert
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Data");
            alert.setHeaderText(null);
            alert.setContentText("Please fill in all fields and select an image!");
            alert.showAndWait();
            return; // stop execution
        }

        try {
            // Create a new movie object
            Movie movie = new Movie();
            movie.setTitle(titleField.getText());
            movie.setDescription(descriptionField.getText());
            movie.setGenre(genreField.getText());
            movie.setDuration(durationField.getText());
            movie.setRelease_date(java.sql.Date.valueOf(releaseDatePicker.getValue())); // convert LocalDate to java.sql.Date
            movie.setImage(selectedImageFile != null ? selectedImageFile.getName() : null);

            // Insert into database
            movieDao.insert(movie);

            // Clear fields after insertion
            clearFields();

            // Success message
            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setTitle("Success");
            successAlert.setHeaderText(null);
            successAlert.setContentText("Movie inserted successfully!");
            successAlert.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void importBtnClicked(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Movie Poster");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );

        // Open dialog
        File file = fileChooser.showOpenDialog(imageView.getScene().getWindow());

        if (file != null) {
            selectedImageFile = file;
            Image image = new Image(file.toURI().toString());
            imageView.setImage(image);
        }
    }

    private void clearFields() {
        titleField.clear();
        descriptionField.clear();
        genreField.clear();
        durationField.clear();
        releaseDatePicker.setValue(null);
        imageView.setImage(null);
        selectedImageFile = null;
    }

}

