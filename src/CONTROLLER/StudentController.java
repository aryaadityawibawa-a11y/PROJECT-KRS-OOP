/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONTROLLER;
import DAO.StudentDao;
import MODEL.Student;
import java.util.List;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Asus
 */
public class StudentController {
    private StudentDao studentDao;

    public StudentController() {
        this.studentDao = new StudentDao();
    }

   
    public DefaultTableModel getStudentTableModel(String searchKeyword, int page, int dataPerPage) {
        
        int offset = (page - 1) * dataPerPage; 
        
        List<Student> students = studentDao.getStudents(searchKeyword, offset, dataPerPage);
        String[] columnNames = {"ID Card", "Nama", "NIM", "Progress Studi", "Jumlah SKS"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        for (Student s : students) {
            Object[] row = {
                s.getIdCard(), 
                s.getName(), 
                s.getNIM(), 
                s.getStudyProgress(), 
                s.getJumlahSks()
            };
            tableModel.addRow(row);
        }
        return tableModel;
    }

    
    public void addStudent(String idCard, String name, String nim, String progress, int sks) {
        Student newStudent = new Student(idCard, name, nim, progress, sks);
        studentDao.insertStudent(newStudent);
    }

    
    public void editStudent(String idCard, String name, String nim, String progress, int sks) {
        Student updatedStudent = new Student(idCard, name, nim, progress, sks);
        studentDao.updateStudent(updatedStudent);
    }

   
    public void removeStudent(String nim) {
        studentDao.deleteStudent(nim);
    }

    public List<Student> getStudent() {
        
        return studentDao.getStudents("", 0, 1000);
    }

    public void deleteStudent(int selectedStudentID) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}