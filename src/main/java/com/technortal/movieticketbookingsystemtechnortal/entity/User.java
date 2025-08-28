package com.technortal.movieticketbookingsystemtechnortal.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class User {
    private int uid;
    private String uname;
    private String email;
    private String password;

    public User() {
        // Default constructor
    }
}
