/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomRepository {
    private Connection conn;
    public RoomRepository(Connect db) {
        this.conn = db.getConnection();
    }
    public List<Rooms> loadAll() throws SQLException {
        List<Rooms> rooms = new ArrayList();
        String sql = "SELECT * FROM [Hotel Rooms]";
        try (PreparedStatement ps = conn.prepareStatement(sql); 
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Rooms room = new Rooms(
                        rs.getInt("TypeID"),
                        rs.getString("TypeName"),
                        rs.getInt("Beds"),
                        rs.getDouble("CostPerPerson"),
                        rs.getString("RoomAvailability")
                );
                rooms.add(room);
            }
        }
        return rooms;
    }
    public void add(Rooms room) throws SQLException {
        String sql = "INSERT INTO [Hotel Rooms]"
                + "(TypeName, Beds, CostPerPerson, RoomAvailability) "
                + "Values (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, room.getTypeName());
            ps.setInt(2, room.getBeds());
            ps.setDouble(3, room.getCostPerPerson());
            ps.setString(4, room.getAvailability());
            ps.executeUpdate();
        }
    }
    public void update(Rooms room) throws SQLException {
        String sql = "UPDATE [Hotel Rooms] SET "
                + "TypeName = ?, Beds = ?, CostPerPerson = ?, "
                + "RoomAvailability = ?, WHERE TypeID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, room.getTypeName());
            ps.setInt(2, room.getBeds());
            ps.setDouble(3, room.getCostPerPerson());
            ps.setString(4, room.getAvailability());
            ps.setInt(5, room.getTypeID());
            ps.executeUpdate();
        }
    }
    public void delete(int typeID) throws SQLException {
        String sql = "DELETE FROM [Hotel Rooms] WHERE TypeID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, typeID);
            ps.executeUpdate();
        }
    }
    public void updatePrice(int typeID, double newPrice) throws SQLException {
        String sql = "UPDATE [Hotel Rooms] SET CostPerPerson = ? "
                + "WHERE TypeID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newPrice);
            ps.setInt(2, typeID);
            ps.executeUpdate();
        }
    }
}
