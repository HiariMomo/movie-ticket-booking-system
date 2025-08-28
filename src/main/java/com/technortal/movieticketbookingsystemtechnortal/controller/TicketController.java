package com.technortal.movieticketbookingsystemtechnortal.controller;
import com.technortal.movieticketbookingsystemtechnortal.dao.TicketDao;
import com.technortal.movieticketbookingsystemtechnortal.dao.TimeTableDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Movie;
import com.technortal.movieticketbookingsystemtechnortal.entity.Ticket;
import com.technortal.movieticketbookingsystemtechnortal.entity.TimeTable;
import javafx.scene.Node;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.stage.Stage;

public class TicketController {

        @FXML
        private Button btnBuy;

        @FXML
        private Button btnClear;

        @FXML
        private TextField titleField;

        @FXML
        private ComboBox<String> dateTime;

        @FXML
        private ComboBox<String> seatType;

        @FXML
        private Label priceLabel;

        @FXML
        private Spinner<Integer> quantitySpinner;

        @FXML
        private Label totalPrice;

        private Movie movie;
        private List<TimeTable> showtimes;

        private final int NORMAL_PRICE = 5000;
        private final int SPECIAL_PRICE = 10000;

        public void setMovie(Movie movie) {
            this.movie = movie;
            if (movie != null && titleField != null) {
                titleField.setText(movie.getTitle());
                loadShowtimes();
            }
        }

        private void loadShowtimes() {
            if (movie == null) return;

            TimeTableDao ttdao = new TimeTableDao();
            this.showtimes = ttdao.getShowtimesByMovieId(movie.getMovie_id());

            dateTime.getItems().clear();
            for (TimeTable t : this.showtimes) {
                String display = t.getShowdate().toString() + " " + t.getShowtime();
                dateTime.getItems().add(display);
            }

            if (!dateTime.getItems().isEmpty()) {
                dateTime.getSelectionModel().selectFirst();
            }
        }

        @FXML
        private void initialize() {
            seatType.getItems().addAll("Normal Class", "Special Class");
            seatType.getSelectionModel().selectFirst();

            // Set quantity spinner to allow numbers from 1 to 10, default 1
            SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1);
            quantitySpinner.setValueFactory(valueFactory);

            // Update price when seat type changes
            seatType.setOnAction(event -> {
                updatePrice();
                updateTotal();
            });
            quantitySpinner.valueProperty().addListener((obs, oldVal, newVal) -> updateTotal());
            updatePrice();
            updateTotal();
        }

        private void updatePrice() {
            String selected = seatType.getValue();
            int price = 0;
            if ("Normal Class".equals(selected)) {
                price = NORMAL_PRICE;
            } else if ("Special Class".equals(selected)) {
                price = SPECIAL_PRICE;
            }
            priceLabel.setText(price + " MMK");
        }

        private void updateTotal() {
            int quantity = quantitySpinner.getValue();
            int price = "Normal Class".equals(seatType.getValue()) ? NORMAL_PRICE : SPECIAL_PRICE;
            totalPrice.setText((price * quantity) + " MMK");
        }

        @FXML
        void buyBtnHandled(ActionEvent event) {
            int index = dateTime.getSelectionModel().getSelectedIndex();
            if (index == -1) {
                showAlert("Please select a showtime.");
                return;
            }

            int uid = com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance().getUid();
            if (uid == 0) { // user not logged in
                showAlert("Please log in to book a ticket.");
                return;
            }

            TimeTable selectedShowtime = showtimes.get(index);
            int showtimeId = selectedShowtime.getShowtimeId();

            String seat = seatType.getSelectionModel().getSelectedItem();

            // booking date = today
            Date today = new Date();

            Ticket ticket = new Ticket();
            ticket.setUid(uid);
            ticket.setShowTimeId(showtimeId);
            ticket.setSeat_type(seat);
            ticket.setBookingDate(today);
            ticket.setQuantity(quantitySpinner.getValue());
            ticket.setTotalCost(totalPrice.getText().replace(" MMK", ""));

            TicketDao dao = new TicketDao();
            boolean success = dao.insert(ticket);

            if (success) {
                showAlert("Booking successful");
                ((Stage) btnBuy.getScene().getWindow()).close();
            } else {
                showAlert("Booking failed. Please try again.");
            }
        }

        @FXML
        void clearBtnHandled(ActionEvent event) {
            seatType.getSelectionModel().selectFirst();
            if (!dateTime.getItems().isEmpty()) dateTime.getSelectionModel().selectFirst();
            quantitySpinner.getValueFactory().setValue(1);
            updatePrice();
            updateTotal();
        }

        private void showAlert(String msg) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText(msg);
            alert.showAndWait();
        }
}

