package com.technortal;

import com.technortal.movieticketbookingsystemtechnortal.MovieTicketBookingSystem;

public interface ApplicationLauncher {
    static void main(String... args) {
        new MovieTicketBookingSystem(args);
    }
}
