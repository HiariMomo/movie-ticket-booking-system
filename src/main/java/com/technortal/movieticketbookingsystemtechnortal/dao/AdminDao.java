package com.technortal.movieticketbookingsystemtechnortal.dao;

import com.technortal.movieticketbookingsystemtechnortal.db.DBConfig;
import com.technortal.movieticketbookingsystemtechnortal.entity.Admin;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

public class AdminDao {
        private JdbcTemplate jdbcTemplate = DBConfig.getJdbcTemplate();

        public Admin authenticate(String email, String password) {
            try {
                return jdbcTemplate.queryForObject(
                        "SELECT * FROM admin WHERE email = ? AND password = ?",
                        new BeanPropertyRowMapper<>(Admin.class),
                        email, password
                );
            } catch (Exception e) {
                return null;
            }
        }
    }
