package com.technortal.movieticketbookingsystemtechnortal.entity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.Date;

@Getter
@Setter
@ToString
public class Ticket {
    private int ticketId;
    private int uid;
    private int showTimeId;
    private String seat_type;
    private Date bookingDate;
    private int quantity;
    private String totalCost;

    private transient String username;
    private transient String email;
    private transient String movieTitle;
    private transient String showdate;
    private transient String showtime;

    public Ticket() {
        // Default constructor
    }
}
