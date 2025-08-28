package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.dao.MovieDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Movie;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;
import java.text.SimpleDateFormat;

public class MovieDetailController {

    @FXML
    private TextField durationField;

    @FXML
    private TextField genreField;

    @FXML
    private ImageView imageView;

    @FXML
    private TextField releaseDateField;

    @FXML
    private TextField titleField;

    @FXML
    private TextField descriptionField;

    private Movie movie;
    private MovieDao movieDao = new MovieDao();

    public void setMovie(Movie movie) {
        this.movie = movie;

        if (movie != null) {
            titleField.setText(movie.getTitle());
            descriptionField.setText(movie.getDescription());
            genreField.setText(movie.getGenre());
            durationField.setText(String.valueOf(movie.getDuration()));
            if (movie.getRelease_date() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                releaseDateField.setText(sdf.format(movie.getRelease_date()));
            }

            // Load image
            String imagePath = "/com/technortal/movieticketbookingsystemtechnortal/image/" + movie.getImage();
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            imageView.setImage(image);
        }
    }

    @FXML
    void bookBtnClicked(ActionEvent event) {
            try {
                // Load the FXML
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/technortal/movieticketbookingsystemtechnortal/common/buy-ticket.fxml"));
                Parent root = loader.load();

                TicketController ticketController = loader.getController();
                ticketController.setMovie(movie);

                // Get the current stage from the button
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene scene = new Scene(root, 860, 400);
                stage.setScene(scene);
                stage.setTitle("Buy Ticket");
                stage.setResizable(false);
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }

