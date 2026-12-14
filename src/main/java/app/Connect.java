/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
    
    private Connection conn;
    public Connect() throws SQLException {
        conn = DriverManager.getConnection("jdbs:sqlite:chinook.db");
    }
    public Connection getConnection(){
        return conn;
    }
    public void close(){
        try {
            if (conn != null &&!conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Грепка при затваряне на връзката: " + e.getMessage());
        }
    }
}
