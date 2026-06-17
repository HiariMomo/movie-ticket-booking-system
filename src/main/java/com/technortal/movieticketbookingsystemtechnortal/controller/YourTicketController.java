package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.dao.TicketDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Ticket;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;



public class YourTicketController {

    @FXML
    private TextField bookingDateField;

    @FXML
    private TextField ticketIdField;

    @FXML
    private TextField quantityField;

    @FXML
    private TextField seatField;

    @FXML
    private TextField showdateField;

    @FXML
    private TextField showtimeField;

    @FXML
    private TextField titleField;

    @FXML
    private TextField totalpriceField;

    private final TicketDao ticketDao = new TicketDao();
    private int loggedInUserId;

    @FXML
    public void initialize(){
        loggedInUserId = com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance().getUid();
        System.out.println("Logged-in User ID: " + loggedInUserId);
    }

    public void setTicket(Ticket ticket) {
        if (ticket != null) {
            ticketIdField.setText(String.valueOf(ticket.getTicketId()));
            bookingDateField.setText(ticket.getBookingDate().toString());
            quantityField.setText(String.valueOf(ticket.getQuantity()));
            seatField.setText(ticket.getSeat_type());
            showdateField.setText(ticket.getShowdate());
            showtimeField.setText(ticket.getShowtime());
            titleField.setText(ticket.getMovieTitle());
            totalpriceField.setText(ticket.getTotalCost());
        }
    }

}
