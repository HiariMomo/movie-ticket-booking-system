package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.common.CommonUtil;
import com.technortal.movieticketbookingsystemtechnortal.dao.TimeTableDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.TimeTable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class TimeTableEditController {

    @FXML private ImageView movieImage;
    @FXML private TableColumn<TimeTable, String> movieNameCol;
    @FXML private TableColumn<TimeTable, java.util.Date> showDateCol;
    @FXML private TableColumn<TimeTable, String> showTimeCol;
    @FXML private DatePicker showDatePicker;
    @FXML private ComboBox<String> showtimeCombo;
    @FXML private TableView<TimeTable> timeTable;

    private final TimeTableDao ttdao = new TimeTableDao();
    private int selectedShowtimeId;

    @FXML
    void updateBtnClicked(ActionEvent event) {
        if (selectedShowtimeId == 0) {
            System.out.println("No timetable selected to update!");
            return;
        }

        java.sql.Date showdate = java.sql.Date.valueOf(showDatePicker.getValue());
        String showtime = showtimeCombo.getValue();

        ttdao.updateTimeTable(selectedShowtimeId, showdate, showtime);
        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
        successAlert.setTitle("Success");
        successAlert.setHeaderText(null);
        successAlert.setContentText("ShowTime updated successfully!");
        successAlert.showAndWait();

        TimeTable selected = timeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setShowdate(showdate);
            selected.setShowtime(showtime);
            timeTable.refresh();
        }
    }

    @FXML
    void deleteBtnClicked(ActionEvent event){
        TimeTable selected = timeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert failAlert = new Alert(Alert.AlertType.ERROR);
            failAlert.setTitle("Error");
            failAlert.setHeaderText(null);
            failAlert.setContentText("No ShowTime selected to delete!");
            failAlert.showAndWait();
            return;
        }

        // Delete from DB
        boolean success = ttdao.delete(selected.getShowtimeId());
        if (success) {
            // Remove from TableView list
            timeTable.getItems().remove(selected);

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setTitle("Success");
            successAlert.setHeaderText(null);
            successAlert.setContentText("ShowTime deleted successfully!");
            successAlert.showAndWait();
        } else {
            Alert failAlert = new Alert(Alert.AlertType.ERROR);
            failAlert.setTitle("Error");
            failAlert.setHeaderText(null);
            failAlert.setContentText("Failed to delete showtime!");
            failAlert.showAndWait();
        }
    }

    @FXML
    void backBtnClicked(ActionEvent event){
        CommonUtil.getPrimaryStage().setScene(
                new Scene(CommonUtil.loadFxmlLayout("admin-home.fxml"))
        );
    }

    @FXML
    public void initialize() {
        showtimeCombo.getItems().addAll("10:00 AM", "1:00 PM", "4:00 PM", "7:00 PM");
        showtimeCombo.setValue("10:00 AM");

        movieNameCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        showDateCol.setCellValueFactory(new PropertyValueFactory<>("showdate"));
        showTimeCol.setCellValueFactory(new PropertyValueFactory<>("showtime"));

        // Load data
        ObservableList<TimeTable> list = FXCollections.observableArrayList(ttdao.getAllTimeTables());
        timeTable.setItems(list);

        // Selection listener
        timeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                showMovieImage(newSelection.getMovieId());
            } else {
                movieImage.setImage(null);
            }
        });

        timeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedShowtimeId = newVal.getShowtimeId();
                showDatePicker.setValue(newVal.getShowdate().toLocalDate());
                showtimeCombo.setValue(newVal.getShowtime());
            }
        });
    }

    private void showMovieImage(int movieId) {
            String fileName = ttdao.getMovieImageById(movieId);
            if (fileName == null || fileName.isBlank()) {
                movieImage.setImage(null);
                return;
            }

            String resourcePath = "/com/technortal/movieticketbookingsystemtechnortal/image/" + fileName;
            java.net.URL resUrl = getClass().getResource(resourcePath);
            if (resUrl != null) {
                Image img = new Image(resUrl.toString());
                if (!img.isError()) movieImage.setImage(img);
                else movieImage.setImage(null);
            } else {
                movieImage.setImage(null);
            }
        }
}
