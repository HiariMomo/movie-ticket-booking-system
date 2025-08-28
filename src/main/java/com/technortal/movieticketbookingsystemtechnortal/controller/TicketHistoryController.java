package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.dao.TicketDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Ticket;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class TicketHistoryController {

    @FXML
    private TableColumn<Ticket, String> bookingDateCol;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableView<Ticket> ticketList;

    @FXML
    private TableColumn<Ticket, String> movieNameCol;

    @FXML
    private TableColumn<Ticket, String> priceCol;

    @FXML
    private TableColumn<Ticket, String> quantityCol;

    @FXML
    private Button searchBtn;

    @FXML
    private TableColumn<Ticket, String> seatTypeCol;

    @FXML
    private TableColumn<Ticket, String> showDateCol;

    @FXML
    private TableColumn<Ticket, String> showTimeCol;

    private TicketDao ticketDao= new TicketDao();
    private int loggedInUserId;
    private javafx.stage.Stage ticketStage;

    @FXML
    public void initialize() {
        loggedInUserId = com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance().getUid();
        System.out.println("Logged-in User ID: " + loggedInUserId);

        movieNameCol.setCellValueFactory(new PropertyValueFactory<>("movieTitle"));
        showDateCol.setCellValueFactory(new PropertyValueFactory<>("showdate"));
        showTimeCol.setCellValueFactory(new PropertyValueFactory<>("showtime"));
        seatTypeCol.setCellValueFactory(new PropertyValueFactory<>("seat_type"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("totalCost"));
        bookingDateCol.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));

        loadBookingHistory();

        ticketList.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                openTicketScreen(newVal); // pass the selected ticket
            }
        });
    }

    private void loadBookingHistory() {
        List<Ticket> tickets = ticketDao.findByUserId(loggedInUserId);
        ticketList.setItems(FXCollections.observableArrayList(tickets));
    }

    @FXML
    void searchBtnClicked(ActionEvent event) {
        LocalDate selectedDate = datePicker.getValue();
        if (selectedDate == null) {
            loadBookingHistory();
            return;
        }

        java.sql.Date sqlDate = java.sql.Date.valueOf(selectedDate);
        List<Ticket> filtered = ticketDao.findByUserIdAndDate(loggedInUserId, sqlDate);
        ticketList.setItems(FXCollections.observableArrayList(filtered));
    }

    private void openTicketScreen(Ticket ticket) {
        try {
            if (ticketStage != null && ticketStage.isShowing()) {
                ticketStage.toFront();
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/technortal/movieticketbookingsystemtechnortal/common/user-ticket.fxml"));
            AnchorPane pane = loader.load();

            YourTicketController controller = loader.getController();
            controller.setTicket(ticket);

            ticketStage = new javafx.stage.Stage();
            ticketStage.setTitle("Your Ticket");
            ticketStage.setScene(new javafx.scene.Scene(pane));
            ticketStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            ticketStage.setResizable(false);
            ticketStage.show();

            ticketStage.setOnCloseRequest(e -> ticketStage = null);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
