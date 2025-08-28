module com.technortal.movieticketbookingsystemtechnortal {
    requires javafx.controls;
    requires javafx.fxml;
    requires spring.jdbc;
    requires com.zaxxer.hikari;
    requires static lombok;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires java.desktop;
    requires java.sql;


    opens com.technortal.movieticketbookingsystemtechnortal to javafx.fxml;
    exports com.technortal.movieticketbookingsystemtechnortal;
    exports com.technortal.movieticketbookingsystemtechnortal.controller;
    exports com.technortal.movieticketbookingsystemtechnortal.entity;
    opens com.technortal.movieticketbookingsystemtechnortal.controller to javafx.fxml;

}