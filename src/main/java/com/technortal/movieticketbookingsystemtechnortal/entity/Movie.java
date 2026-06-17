package com.technortal.movieticketbookingsystemtechnortal.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter
@Setter
@ToString

public class Movie {
    private int movie_id;
    private String title;
    private String description;
    private String genre;
    private String duration;
    private Date release_date;
    private String image;

    public Movie() {
        // Default constructor
    }
}
