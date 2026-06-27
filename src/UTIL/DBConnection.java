/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Asus
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/java- db"; 
    private static final String USER = "root"; 
    private static final String PASS = "12345"; 
    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASS);
                System.out.println("Koneksi Database Sukses!");
            } catch (SQLException e) { 
                System.err.println("Koneksi Database Gagal: " + e.getMessage());
            }
        }
        return connection;
    }
}
