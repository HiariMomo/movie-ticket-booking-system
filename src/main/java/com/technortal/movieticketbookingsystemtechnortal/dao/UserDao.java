package com.technortal.movieticketbookingsystemtechnortal.dao;

import com.technortal.movieticketbookingsystemtechnortal.db.DBConfig;
import com.technortal.movieticketbookingsystemtechnortal.entity.User;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class UserDao {
    private JdbcTemplate jdbcTemplate = DBConfig.getJdbcTemplate();

    public void insert(User user) {
        jdbcTemplate.update("INSERT INTO user (uname, email, password) VALUES (?, ?, ?)",
                user.getUname(), user.getEmail(), user.getPassword());
    }

    public boolean emailExists(String email) {
        List<User> users = jdbcTemplate.query(
                "SELECT * FROM user WHERE email = ?",
                new BeanPropertyRowMapper<>(User.class),
                email
        );

        return !users.isEmpty();
    }

    public User authenticate(String email, String password) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM user WHERE email = ? AND password = ?",
                    new BeanPropertyRowMapper<>(User.class),
                    email, password
            );
        } catch (Exception e) {
            return null;
        }
    }

    public User findByEmail(String email) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM user WHERE email = ?",
                    new BeanPropertyRowMapper<>(User.class),
                    email
            );
        } catch (Exception e) {
            return null; // or throw an exception
        }
    }

}
