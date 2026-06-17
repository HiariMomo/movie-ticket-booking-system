package com.technortal.movieticketbookingsystemtechnortal.db;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.jdbc.core.JdbcTemplate;

public class DBConfig {
    private static JdbcTemplate jdbcTemplate;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/technortal");
        config.setUsername("root");
        config.setPassword("ingyin");

        HikariDataSource dataSource = new HikariDataSource(config);
        jdbcTemplate = new JdbcTemplate(dataSource);
        System.out.println("Connected to database");
    }

    //static getter for JdbcTemplate
    public static JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }
}
