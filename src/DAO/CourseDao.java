/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import MODEL.Course;
import UTIL.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDao {
    private Connection conn;

    public CourseDao() {
        conn = DBConnection.getConnection();
    }

    
    public void insertCourse(Course course) {
        
        String sql = "INSERT INTO courses (code, name, sks, semester) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, course.getCode());
            stmt.setString(2, course.getCourseName());
            stmt.setInt(3, course.getSKS()); 
            stmt.setInt(4, course.getSemester());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal Simpan ke Database: " + e.getMessage());
        }
    }

   
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Course course = new Course(
                    rs.getString("code"),
                    rs.getString("name"), 
                    rs.getInt("sks"),
                    rs.getInt("semester")
                );
                courses.add(course);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal Tarik Data Database: " + e.getMessage());
        }
        return courses;
    }

    
    public void updateCourse(Course course) {
       
        String sql = "UPDATE courses SET name=?, sks=?, semester=? WHERE code=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, course.getCourseName());
            stmt.setInt(2, course.getSKS()); 
            stmt.setInt(3, course.getSemester());
            stmt.setString(4, course.getCode());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal Update Database: " + e.getMessage());
        }
    }

   
    public void deleteCourse(String code) {
        String sql = "DELETE FROM courses WHERE code=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, code);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal Hapus dari Database: " + e.getMessage());
        }
    }
}