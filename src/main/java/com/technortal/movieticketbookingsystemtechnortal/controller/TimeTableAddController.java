package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.dao.TimeTableDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.TimeTable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class TimeTableAddController {

    @FXML
    private TextField movieTitleField;

    @FXML
    private DatePicker showDatePicker;

    @FXML
    private ComboBox<String> showTimePicker;

    private final TimeTableDao ttdao = new TimeTableDao();

    @FXML
    public void initialize() {
        showTimePicker.getItems().addAll("10:00 AM", "1:00 PM", "4:00 PM", "7:00 PM");
        showTimePicker.setValue("10:00 AM");
    }

    private int movieId; // store movieId when opening this screen

    public void setMovieData(int id,String title) {
        this.movieId = id;
        movieTitleField.setText(title);
    }

    @FXML
    void selectShowDatePicker(ActionEvent event) {

    }

    @FXML
    void selectShowTimeCombo(ActionEvent event) {

    }

    @FXML
    private void saveShowTime() {
        if (showDatePicker.getValue() == null || showTimePicker.getValue() == null) {
            System.out.println("Please select date and time.");
            return;
        }

        java.sql.Date showDate = java.sql.Date.valueOf(showDatePicker.getValue());
        String showTime = showTimePicker.getValue();

        boolean exists = ttdao.exists(showDate, showTime);
        if (exists) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Duplicate ShowTime");
            alert.setHeaderText(null);
            alert.setContentText("This showtime and date is already booked for another movie!");
            alert.showAndWait();
            return;
        }

        TimeTable timeTable = new TimeTable();
        timeTable.setMovieId(movieId);
        timeTable.setTitle(movieTitleField.getText());
        timeTable.setShowdate(showDate);
        timeTable.setShowtime(showTime);

        boolean success = ttdao.insert(timeTable);
        Alert successAlert;
        if (success) {
            successAlert = new Alert(Alert.AlertType.CONFIRMATION);
            successAlert.setTitle("Success");
            successAlert.setHeaderText(null);
            successAlert.setContentText("ShowTime added successfully!");
            successAlert.showAndWait();
            showDatePicker.getScene().getWindow().hide();
        } else {
            successAlert = new Alert(Alert.AlertType.ERROR);
            successAlert.setTitle("Error");
            successAlert.setHeaderText(null);
            successAlert.setContentText("Failed to add showtime!");
            successAlert.showAndWait();
        }
    }

}
