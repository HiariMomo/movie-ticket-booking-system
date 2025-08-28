package com.technortal.movieticketbookingsystemtechnortal.common;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Session {
    private static final Session INSTANCE = new Session();
    private int uid;
    private String name;

    private Session() { }

    public static Session getInstance() {
        return INSTANCE;
    }
}
