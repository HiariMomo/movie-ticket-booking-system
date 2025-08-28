package com.technortal.movieticketbookingsystemtechnortal.entity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.sql.Date;

@Getter
@Setter
@ToString

public class TimeTable {
    private int showtimeId;
    private int movieId;
    private String title;
    private Date showdate;
    private String showtime;

    public TimeTable(){
        // Default constructor
    }
}
