package dao;

import model.Booking;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public void bookRoom(Booking b) {
        String sql = "INSERT INTO bookings(customer_id, room_id, check_in, check_out) VALUES (?, ?, ?, ?)";
        String updateRoom = "UPDATE rooms SET status='BOOKED' WHERE id=?";

        try (Connection conn = DBConnection.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, b.getCustomerId());
            ps.setInt(2, b.getRoomId());
            ps.setDate(3, b.getCheckIn());
            ps.setDate(4, b.getCheckOut());
            ps.executeUpdate();

            PreparedStatement ps2 = conn.prepareStatement(updateRoom);
            ps2.setInt(1, b.getRoomId());
            ps2.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();

        String sql = "SELECT b.id, c.name AS customer_name, r.room_number, " +
                     "b.check_in, b.check_out " +
                     "FROM bookings b " +
                     "JOIN customers c ON b.customer_id = c.id " +
                     "JOIN rooms r ON b.room_id = r.id";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Booking b = new Booking();

                b.setId(rs.getInt("id"));
                b.setCustomerName(rs.getString("customer_name")); // NEW
                b.setRoomNumber(rs.getString("room_number"));     // NEW
                b.setCheckIn(rs.getDate("check_in"));
                b.setCheckOut(rs.getDate("check_out"));

                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}