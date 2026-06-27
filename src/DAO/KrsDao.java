/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import MODEL.KRS;
import UTIL.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Asus
 */
public class KrsDao {
    private Connection conn;

    public KrsDao() {
        conn = DBConnection.getConnection();
    }

    
    public void insertKrs(String nim, int semester, KRS krs) {
        String sql = "INSERT INTO krs (code, nim, nidn, semester, score, grade) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, krs.getCourse().getCode());
            stmt.setString(2, nim); 

            if (krs.getLecturer() != null) {
                stmt.setString(3, krs.getLecturer().getNIDM()); 
            } else {
                stmt.setNull(3, java.sql.Types.VARCHAR);
            }

            stmt.setInt(4, semester); 
            stmt.setDouble(5, krs.getScore());
            stmt.setString(6, krs.getGrade()); 

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public List<Object[]> getKrsTableData() {
        List<Object[]> krsData = new ArrayList<>();
        String sql = "SELECT * FROM krs";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Object[] row = {
                    rs.getString("nim"),
                    rs.getString("code"),
                    rs.getString("nidn") != null ? rs.getString("nidn") : "-",
                    rs.getInt("semester"),
                    rs.getDouble("score"),
                    rs.getString("grade")
                };
                krsData.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return krsData;
    }

    public void deleteKrs(String nim, String courseCode) {
        String sql = "DELETE FROM krs WHERE nim=? AND code=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nim);
            stmt.setString(2, courseCode);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}