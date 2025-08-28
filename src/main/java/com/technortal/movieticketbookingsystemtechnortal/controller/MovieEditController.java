package com.technortal.movieticketbookingsystemtechnortal.controller;
import com.technortal.movieticketbookingsystemtechnortal.dao.MovieDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Movie;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;


public class MovieEditController {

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

    private Movie movie;
    private MovieDao movieDao = new MovieDao();

    public void setMovie(Movie movie) {
        this.movie = movie;

        if (movie != null) {
            titleField.setText(movie.getTitle());
            descriptionField.setText(movie.getDescription());
            genreField.setText(movie.getGenre());
            durationField.setText(String.valueOf(movie.getDuration()));

            Date releaseDate = movie.getRelease_date();
            if (releaseDate != null) {
                LocalDate localDate = releaseDate.toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();
                releaseDatePicker.setValue(localDate);
            }

            // Load image
            String imagePath = "/com/technortal/movieticketbookingsystemtechnortal/image/" + movie.getImage();
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            imageView.setImage(image);
        }
    }

    private Runnable onMovieRemoved;

    public void setOnMovieRemoved(Runnable onMovieRemoved) {
        this.onMovieRemoved = onMovieRemoved;
    }

    @FXML
    void removeBtnClicked(ActionEvent event) {
        movieDao.delete(movie.getMovie_id());

        // Call the callback to notify AdminHomeController
        if (onMovieRemoved != null) {
            onMovieRemoved.run();
        }

        // Close the detail window
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();

        // Show success alert
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Movie Removed");
        alert.setHeaderText(null);
        alert.setContentText("Successfully removed movie: " + movie.getTitle());
        alert.showAndWait();
    }


    @FXML
    void updateBtnClicked(ActionEvent event) {
        movie.setTitle(titleField.getText());
        movie.setDescription(descriptionField.getText());
        movie.setGenre(genreField.getText());
        movie.setDuration(durationField.getText());
        LocalDate localDate = releaseDatePicker.getValue();
        if (localDate != null) {
            Date utilDate = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
            movie.setRelease_date(utilDate);
        }
        movieDao.update(movie);
        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
        successAlert.setTitle("Success");
        successAlert.setHeaderText(null);
        successAlert.setContentText("Movie updated successfully!");
        successAlert.showAndWait();
    }

    @FXML
    void addTimeBtnClicked(ActionEvent event) {
        try {
            // Load FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/technortal/movieticketbookingsystemtechnortal/common/timetable-add.fxml"));
            Parent root = loader.load();

            // Get the controller of the new screen
            TimeTableAddController controller = loader.getController();

            // Pass movie info to timetable-add controller
            controller.setMovieData(movie.getMovie_id(), movie.getTitle());

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Add ShowTime");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}

