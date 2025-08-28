package com.technortal.movieticketbookingsystemtechnortal;

import com.technortal.movieticketbookingsystemtechnortal.common.CommonUtil;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class MovieTicketBookingSystem extends Application {
        public MovieTicketBookingSystem() {
    }

    public MovieTicketBookingSystem(String... args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        InputStream imageStream = getClass().getResourceAsStream("image/logo.jpg");
        Image image= new Image(imageStream);
        stage.getIcons().add(image);
        new CommonUtil(stage);

        Scene scene = new Scene(CommonUtil.loadFxmlLayout("login.fxml"));
        CommonUtil.getPrimaryStage().setTitle("Movie Ticket Booking System Technortal");
        CommonUtil.setResizable(false);
        CommonUtil.getPrimaryStage().setScene(scene);
        CommonUtil.getPrimaryStage().show();
    }
}
