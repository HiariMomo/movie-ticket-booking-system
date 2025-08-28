package com.technortal.movieticketbookingsystemtechnortal.dao;

import com.technortal.movieticketbookingsystemtechnortal.db.DBConfig;
import com.technortal.movieticketbookingsystemtechnortal.entity.Ticket;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;

public class TicketDao {
    private final JdbcTemplate jdbcTemplate = DBConfig.getJdbcTemplate();

    public boolean insert(Ticket ticket) {
        String sql = "INSERT INTO ticket (uid, showtime_id, seat_type, booking_date, quantity, total_cost) VALUES (?, ?, ?, ?, ?, ?)";
        int rows = jdbcTemplate.update(sql,
                ticket.getUid(),
                ticket.getShowTimeId(),
                ticket.getSeat_type(),
                new java.sql.Date(ticket.getBookingDate().getTime()),
                ticket.getQuantity(),
                ticket.getTotalCost()
        );
        return rows > 0;
    }

    public List<Ticket> findAllWithDetails() {
        String sql = "SELECT tk.ticket_id, " +
                "tk.uid, " +
                "u.uname, " +
                "u.email, " +
                "m.title, " +
                "tt.showdate, " +
                "tt.showtime, " +
                "tk.seat_type " +
                "FROM ticket tk " +
                "JOIN timetable tt ON tk.showtime_id = tt.showtime_id " +
                "JOIN user u ON tk.uid = u.uid " +
                "JOIN movie m ON tt.movie_id = m.movie_id";


        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Ticket ticket = new Ticket();
            ticket.setTicketId(rs.getInt("ticket_id"));
            ticket.setUid(rs.getInt("uid"));
            ticket.setSeat_type(rs.getString("seat_type"));
            ticket.setShowdate(rs.getString("showdate"));
            ticket.setShowtime(rs.getString("showtime"));

            // Set transient fields
            ticket.setUsername(rs.getString("uname"));
            ticket.setEmail(rs.getString("email"));
            ticket.setMovieTitle(rs.getString("title"));

            return ticket;
        });
    }

    public List<Ticket> findByBookingDate(java.sql.Date bookingDate) {
        String sql = "SELECT tk.ticket_id, tk.uid, u.uname, u.email, " +
                "m.title, tt.showdate, tt.showtime, tk.seat_type, tk.booking_date " +
                "FROM ticket tk " +
                "JOIN timetable tt ON tk.showtime_id = tt.showtime_id " +
                "JOIN user u ON tk.uid = u.uid " +
                "JOIN movie m ON tt.movie_id = m.movie_id " +
                "WHERE tk.booking_date = ?";

        return jdbcTemplate.query(sql, new Object[]{bookingDate}, (rs, rowNum) -> {
            Ticket ticket = new Ticket();
            ticket.setTicketId(rs.getInt("ticket_id"));
            ticket.setUid(rs.getInt("uid"));
            ticket.setUsername(rs.getString("uname"));
            ticket.setEmail(rs.getString("email"));
            ticket.setMovieTitle(rs.getString("title"));
            ticket.setShowdate(rs.getString("showdate"));
            ticket.setShowtime(rs.getString("showtime"));
            ticket.setSeat_type(rs.getString("seat_type"));
            return ticket;
        });
    }

    public List<Ticket> findByUserId(int uid) {
        String sql = "SELECT m.title AS movieTitle, " +
                "tk.ticket_id AS ticketId, " +
                "tt.showdate AS showdate, " +
                "tt.showtime AS showtime, " +
                "tk.seat_type AS seatType, " +
                "tk.quantity AS quantity, " +
                "tk.total_cost AS totalCost, " +
                "tk.booking_date AS bookingDate " +
                "FROM ticket tk " +
                "JOIN timetable tt ON tk.showtime_id = tt.showtime_id " +
                "JOIN movie m ON tt.movie_id = m.movie_id " +
                "WHERE tk.uid = ?";

        return jdbcTemplate.query(sql, new Object[]{uid}, (rs, rowNum) -> {
            Ticket ticket = new Ticket();
            ticket.setMovieTitle(rs.getString("movieTitle"));
            ticket.setTicketId(rs.getInt("ticketId"));
            ticket.setShowdate(rs.getString("showdate"));
            ticket.setShowtime(rs.getString("showtime"));
            ticket.setSeat_type(rs.getString("seatType"));
            ticket.setQuantity(rs.getInt("quantity"));
            ticket.setTotalCost(rs.getString("totalCost") + " MMK");
            ticket.setBookingDate(rs.getDate("bookingDate"));
            return ticket;
        });
    }

    public List<Ticket> findByUserIdAndDate(int uid, java.sql.Date bookingDate) {
        String sql = "SELECT m.title AS movieTitle, " +
                "tk.ticket_id AS ticketId, " +
                "tt.showdate AS showdate, " +
                "tt.showtime AS showtime, " +
                "tk.seat_type AS seatType, " +
                "tk.quantity AS quantity, " +
                "tk.total_cost AS totalCost, " +
                "tk.booking_date AS bookingDate " +
                "FROM ticket tk " +
                "JOIN timetable tt ON tk.showtime_id = tt.showtime_id " +
                "JOIN movie m ON tt.movie_id = m.movie_id " +
                "WHERE tk.uid = ? AND DATE(tk.booking_date) = ?";

        return jdbcTemplate.query(sql, new Object[]{uid, bookingDate}, (rs, rowNum) -> {
            Ticket t = new Ticket();
            t.setMovieTitle(rs.getString("movieTitle"));
            t.setTicketId(rs.getInt("ticketId"));
            t.setShowdate(rs.getString("showdate"));
            t.setShowtime(rs.getString("showtime"));
            t.setSeat_type(rs.getString("seatType"));
            t.setQuantity(rs.getInt("quantity"));
            t.setTotalCost(rs.getString("totalCost"));
            t.setBookingDate(rs.getDate("bookingDate"));
            return t;
        });
    }
}
