/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import MODEL.Lecturer;
import UTIL.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LecturerDao {
    private Connection conn;

    public LecturerDao() {
        conn = DBConnection.getConnection();
    }

    
    public void insertLecturer(Lecturer lecturer) {
      
        String sql = "INSERT INTO lectures (cardID, name, nidn, expertise) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, lecturer.getIdCard());
            stmt.setString(2, lecturer.getName());
            stmt.setString(3, lecturer.getNIDM());
            stmt.setString(4, lecturer.getExpertise());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal Simpan ke Database: " + e.getMessage());
        }
    }

    
    public List<Lecturer> getAllLecturers() {
        List<Lecturer> lecturers = new ArrayList<>();
       
        String sql = "SELECT * FROM lectures";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Lecturer lecturer = new Lecturer(
                    rs.getString("cardID"), 
                    rs.getString("name"),
                    rs.getString("nidn"),
                    rs.getString("expertise")
                );
                lecturers.add(lecturer);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal Tarik Data Database: " + e.getMessage());
        }
        return lecturers;
    }

    
    public void updateLecturer(Lecturer lecturer) {
        
        String sql = "UPDATE lectures SET cardID=?, name=?, expertise=? WHERE nidn=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, lecturer.getIdCard());
            stmt.setString(2, lecturer.getName());
            stmt.setString(3, lecturer.getExpertise());
            stmt.setString(4, lecturer.getNIDM()); 
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal Update Database: " + e.getMessage());
        }
    }

   
    public void deleteLecturer(String nidn) {
       
        String sql = "DELETE FROM lectures WHERE nidn=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nidn);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal Hapus dari Database: " + e.getMessage());
        }
    }
}