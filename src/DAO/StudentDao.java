/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import MODEL.Student;
import UTIL.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Asus
 */
public class StudentDao {
    private Connection conn;

    public StudentDao() {
        conn = DBConnection.getConnection();
    }

    public void insertStudent(Student student) {
       
        String sql = "INSERT INTO students (cardID, name, NIM, studiProgram) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, student.getIdCard()); 
            stmt.setString(2, student.getName());   
            stmt.setString(3, student.getNIM()); 
            stmt.setString(4, student.getStudyProgress());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Student> getStudents(String searchKeyword, int offset, int limit) {
        List<Student> studentsList = new ArrayList<>();
        
        String sql = "SELECT * FROM students WHERE name LIKE ? OR NIM LIKE ? LIMIT ? OFFSET ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            String keyword = "%" + searchKeyword + "%";
            stmt.setString(1, keyword);
            stmt.setString(2, keyword);
            stmt.setInt(3, limit);
            stmt.setInt(4, offset);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    
                    Student student = new Student(
                        rs.getString("cardID"),
                        rs.getString("name"),
                        rs.getString("NIM"),
                        rs.getString("studiProgram"),
                        0 
                    );
                    studentsList.add(student);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentsList;
    }

    public void updateStudent(Student student) {
       
        String sql = "UPDATE students SET cardID=?, name=?, studiProgram=? WHERE NIM=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, student.getIdCard());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getStudyProgress());
            stmt.setString(4, student.getNIM()); 
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(String nim) {
        String sql = "DELETE FROM students WHERE NIM=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nim);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}