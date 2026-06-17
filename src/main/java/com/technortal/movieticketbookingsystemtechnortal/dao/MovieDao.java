package com.technortal.movieticketbookingsystemtechnortal.dao;

import com.technortal.movieticketbookingsystemtechnortal.db.DBConfig;
import com.technortal.movieticketbookingsystemtechnortal.entity.Movie;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class MovieDao {
    private JdbcTemplate jdbcTemplate = DBConfig.getJdbcTemplate();

    public List<Movie> getAllMovies() {
        return jdbcTemplate.query(
                "select * from movie",new BeanPropertyRowMapper<>(Movie.class));
    }

    public void insert(Movie movie) {
        String sql = "INSERT INTO movie (title, description, genre, duration, release_date, image) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                movie.getTitle(),
                movie.getDescription(),
                movie.getGenre(),
                movie.getDuration(),
                movie.getRelease_date(),
                movie.getImage()
        );
    }

    // Update
    public void update(Movie movie) {
        String sql = "UPDATE movie SET title=?, description=?, genre=?, duration=?, release_date=?, image=? WHERE movie_id=?";
        jdbcTemplate.update(sql,
                movie.getTitle(),
                movie.getDescription(),
                movie.getGenre(),
                movie.getDuration(),
                movie.getRelease_date(),
                movie.getImage(),
                movie.getMovie_id()
        );
    }

    // Delete
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM movie WHERE movie_id=?", id);
    }
}
