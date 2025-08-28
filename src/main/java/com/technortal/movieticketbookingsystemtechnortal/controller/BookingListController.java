package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.dao.TicketDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Ticket;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.List;

import java.time.LocalDate;

public class BookingListController {

    @FXML
    private TableView<Ticket> bookingList;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableColumn<Ticket, String> ticketIdCol;

    @FXML
    private TableColumn<Ticket, String> userNameCol;

    @FXML
    private TableColumn<Ticket, String> emailCol;

    @FXML
    private TableColumn<Ticket, String> movieNameCol;

    @FXML
    private TableColumn<Ticket, String> seatTypeCol;

    @FXML
    private TableColumn<Ticket, String> showDateCol;

    @FXML
    private TableColumn<Ticket, String> showTimeCol;

    @FXML
    private Button searchBtn;

    @FXML
    void searchBtnClicked(ActionEvent event) {
        // Get the selected date from DatePicker
        LocalDate selectedDate = datePicker.getValue();
        if (selectedDate != null) {
            // Convert LocalDate to java.sql.Date for query
            java.sql.Date sqlDate = java.sql.Date.valueOf(selectedDate);

            // Get filtered tickets
            TicketDao dao = new TicketDao();
            List<Ticket> filteredTickets = dao.findByBookingDate(sqlDate);

            // Update TableView
            bookingList.setItems(FXCollections.observableArrayList(filteredTickets));
        } else {
            // If no date selected, show all bookings
            TicketDao dao = new TicketDao();
            bookingList.setItems(FXCollections.observableArrayList(dao.findAllWithDetails()));
        }
    }

    public void initialize() {
        ticketIdCol.setCellValueFactory(new PropertyValueFactory<>("ticketId"));
        userNameCol.setCellValueFactory(new PropertyValueFactory<>("username"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        movieNameCol.setCellValueFactory(new PropertyValueFactory<>("movieTitle"));
        seatTypeCol.setCellValueFactory(new PropertyValueFactory<>("seat_type"));
        showDateCol.setCellValueFactory(new PropertyValueFactory<>("showdate"));
        showTimeCol.setCellValueFactory(new PropertyValueFactory<>("showtime"));

        TicketDao dao = new TicketDao();
        bookingList.setItems(FXCollections.observableArrayList(dao.findAllWithDetails()));
    }


}
