package com.technortal.movieticketbookingsystemtechnortal.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Admin {
    private int id;
    private String name;
    private String email;
    private String password;

    public Admin() {
        // Default constructor
    }
}
