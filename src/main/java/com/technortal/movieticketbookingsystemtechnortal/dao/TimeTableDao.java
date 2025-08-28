package com.technortal.movieticketbookingsystemtechnortal.dao;

import com.technortal.movieticketbookingsystemtechnortal.db.DBConfig;
import com.technortal.movieticketbookingsystemtechnortal.entity.TimeTable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class TimeTableDao {
    private final JdbcTemplate jdbcTemplate = DBConfig.getJdbcTemplate();

    public List<TimeTable> getAllTimeTables() {
        String sql = "SELECT t.showtime_id, t.movie_id, m.title, t.showdate, t.showtime " +
                "FROM timetable t " +
                "JOIN movie m ON t.movie_id = m.movie_id";
        return jdbcTemplate.query(sql, (ResultSet rs, int rowNum) -> {
            TimeTable tt = new TimeTable();
            tt.setShowtimeId(rs.getInt("showtime_id"));
            tt.setMovieId(rs.getInt("movie_id"));
            tt.setTitle(rs.getString("title"));
            tt.setShowdate(rs.getDate("showdate"));
            tt.setShowtime(rs.getString("showtime"));
            return tt;
        });
    }

    public String getMovieImageById(int movieId) {
        String sql = "SELECT image FROM movie WHERE movie_id = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{movieId}, String.class);
    }

    public void updateTimeTable(int showtimeId, java.sql.Date showdate, String showtime) {
        String sql = "UPDATE timetable SET showdate = ?, showtime = ? WHERE showtime_id = ?";
        jdbcTemplate.update(sql, showdate, showtime, showtimeId);
    }

    public boolean insert(TimeTable t) {
        String sql = "INSERT INTO timetable (movie_id, showdate, showtime) VALUES (?, ?, ?)";
        int rows = jdbcTemplate.update(sql, t.getMovieId(), t.getShowdate(), t.getShowtime());
        return rows > 0;
    }

    public boolean delete(int showtimeId) {
        String sql = "DELETE FROM timetable WHERE showtime_id = ?";
        int rowsAffected = jdbcTemplate.update(sql, showtimeId);
        return rowsAffected > 0;
    }

    public boolean exists(java.sql.Date showDate, String showTime) {
        String sql = "SELECT COUNT(*) FROM timetable WHERE showdate = ? AND showtime = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, showDate, showTime);
        return count != null && count > 0;
    }

    public List<TimeTable> getShowtimesByMovieId(int movieId) {
        String sql = "SELECT * FROM timetable WHERE movie_id = ?";

        return jdbcTemplate.query(sql, new Object[]{movieId}, new RowMapper<TimeTable>() {
            @Override
            public TimeTable mapRow(ResultSet rs, int rowNum) throws SQLException, SQLException {
                TimeTable t = new TimeTable();
                t.setShowtimeId(rs.getInt("showtime_id"));
                t.setMovieId(rs.getInt("movie_id"));
                t.setShowdate(rs.getDate("showdate"));
                t.setShowtime(rs.getString("showtime"));
                return t;
            }
        });
    }

}
