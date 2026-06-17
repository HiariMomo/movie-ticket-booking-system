package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.common.CommonUtil;
import com.technortal.movieticketbookingsystemtechnortal.dao.MovieDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Movie;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.ScrollPane;
import java.io.IOException;
import java.util.List;

public class AdminHomeController {

    @FXML
    private Button addMovieBtn;

    @FXML
    private Label adminIcon;

    @FXML
    private Label lblName;

    @FXML
    private Button editScreenBtn;

    @FXML
    private Label logOutIcon;

    @FXML
    private Button lookBookingBtn;

    @FXML
    private FlowPane movieContainer;

    @FXML
    private ScrollPane scrollPane;

    @FXML
    private Button signOutBtn;

    private MovieDao movieDao = new MovieDao();

    @FXML
    public void initialize() {
        loadMovies();

        // Optional: Set spacing and alignment
        movieContainer.setPrefWidth(700); // Lock this width for exact 3 posters per row
        movieContainer.setHgap(20);
        movieContainer.setVgap(20);
        movieContainer.setStyle("-fx-padding: 10;");
        movieContainer.setAlignment(javafx.geometry.Pos.TOP_LEFT);

        // Create a FontAwesome HOME icon
        FontIcon userIcon = new FontIcon(FontAwesomeSolid.USER);
        userIcon.setIconSize(15); // Set the size of the icon

        // Set the icon as the graphic of your label
        adminIcon.setGraphic(userIcon);
        adminIcon.setText("");

        FontIcon signoutIcon = new FontIcon(FontAwesomeSolid.SIGN_OUT_ALT);
        signoutIcon.setIconSize(20); // Set the size of the icon

        // Set the icon as the graphic of your label
        logOutIcon.setGraphic(signoutIcon);
        logOutIcon.setText("");

        String adminName = com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance().getName();
        if (adminName != null && !adminName.isEmpty()) {
            lblName.setText("Welcome, " + adminName);
        } else {
            lblName.setText("Welcome, Admin!");
        }

    }

    @FXML
    private void handleLogOut() {
        try {
            // Load login.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/technortal/movieticketbookingsystemtechnortal/common/login.fxml"));
            Parent loginRoot = loader.load();

            // Get the current stage from the button
            Stage stage = (Stage) signOutBtn.getScene().getWindow();

            // Set login scene to the current stage
            stage.setScene(new Scene(loginRoot));
            stage.setTitle("Login");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void addMovieBtnClicked(ActionEvent event) {
        Scene scene = new Scene(CommonUtil.loadFxmlLayout("movie-add.fxml"));
        CommonUtil.getPrimaryStage().setScene(scene);
        CommonUtil.getPrimaryStage().setTitle("Add Movie");
    }

    @FXML
    void screenBtnClicked(ActionEvent event) {
        Scene scene = new Scene(CommonUtil.loadFxmlLayout("timetable-edit.fxml"));
        CommonUtil.getPrimaryStage().setScene(scene);
        CommonUtil.getPrimaryStage().setTitle("Edit Screen Times");
    }

    private void loadMovies() {
        List<Movie> movies = movieDao.getAllMovies(); // fetch from DB
        movieContainer.getChildren().clear();

        for (Movie movie : movies) {
            String imagePath = "/com/technortal/movieticketbookingsystemtechnortal/image/" + movie.getImage();
            Image poster = new Image(getClass().getResourceAsStream(imagePath));

            ImageView posterView = new ImageView(poster);
            posterView.setFitWidth(150);
            posterView.setFitHeight(220);
            posterView.setPreserveRatio(false);
            posterView.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 5, 0, 0, 2);");
            posterView.setOnMouseClicked(event -> openMovieDetail(movie));
            movieContainer.getChildren().add(posterView);
        }
    }

    private void openMovieDetail(Movie movie) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/technortal/movieticketbookingsystemtechnortal/common/movie-edit.fxml"));
            Parent root = loader.load();

            // Pass the movie to the detail controller
            MovieEditController controller = loader.getController();
            controller.setMovie(movie);

            // Pass a callback to reload movies after deletion
            controller.setOnMovieRemoved(() -> loadMovies());

            // Create new window (Stage)
            Stage detailStage = new Stage();
            Scene scene = new Scene(root, 700, 480);
            detailStage.setScene(scene);
            detailStage.setTitle(movie.getTitle());
            detailStage.setResizable(false);

            // Optional: Make detail window modal (blocks clicks on main window)
            detailStage.initOwner(movieContainer.getScene().getWindow());
            detailStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void bookingLIstBtnClicked(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/technortal/movieticketbookingsystemtechnortal/common/booking-list.fxml"));
            Parent root = loader.load();

            // Pass the movie to the detail controller
            BookingListController controller = loader.getController();

            // Create new window (Stage)
            Stage detailStage = new Stage();
            Scene scene = new Scene(root, 1110, 570);
            detailStage.setScene(scene);
            detailStage.setResizable(false);

            // Optional: Make detail window modal (blocks clicks on main window)
            detailStage.initOwner(movieContainer.getScene().getWindow());
            detailStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
