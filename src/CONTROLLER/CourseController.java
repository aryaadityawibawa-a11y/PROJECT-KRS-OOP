/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONTROLLER;
import DAO.CourseDao;
import MODEL.Course;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Asus
 */
public class CourseController {
    private CourseDao courseDao;

    public CourseController() {
        this.courseDao = new CourseDao();
    }

    
    public DefaultTableModel getCourseTableModel() {
        List<Course> courses = courseDao.getAllCourses();
        
        
        String[] columnNames = {"ID", "Kode", "Nama", "SKS", "Semester"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        int idUrut = 1; 

        for (Course c : courses) {
            Object[] row = {
                idUrut++,          
                c.getCode(),       
                c.getCourseName(), 
                c.getSKS(),        
                c.getSemester()    
            };
            tableModel.addRow(row);
        }
        return tableModel;
    }

    public void addCourse(String code, String name, int sks, int semester) {
        Course newCourse = new Course(code, name, sks, semester);
        courseDao.insertCourse(newCourse);
    }

    public void editCourse(String code, String name, int sks, int semester) {
        Course updatedCourse = new Course(code, name, sks, semester);
        courseDao.updateCourse(updatedCourse);
    }

    public void removeCourse(String code) {
        courseDao.deleteCourse(code);
    }
}