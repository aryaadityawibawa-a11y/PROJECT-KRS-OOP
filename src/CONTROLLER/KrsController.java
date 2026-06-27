/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONTROLLER;
import DAO.KrsDao;
import MODEL.KRS;
import MODEL.Student;
import MODEL.Course;
import MODEL.Lecturer;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Asus
 */
public class KrsController {
    private KrsDao krsDao;

    public KrsController() {
        this.krsDao = new KrsDao();
    }

    
    public DefaultTableModel getKrsTableModel() {
        List<Object[]> krsData = krsDao.getKrsTableData();
        String[] columnNames = {"NIM", "Kode Matkul", "NIDN Dosen", "Semester", "Nilai Angka", "Grade"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        for (Object[] row : krsData) {
            tableModel.addRow(row);
        }
        return tableModel;
    }

   
    public void addKrs(Student student, Course course, Lecturer lecturer, double score, int semester) {
        
        KRS newKrs = new KRS(course, score);
        
        
        newKrs.setLecturer(lecturer);
        newKrs.setSemester(semester);
        
        
        student.addKRS(newKrs); 
        
       
        krsDao.insertKrs(student.getNIM(), semester, newKrs);
    }
    
    
    public void removeKrs(String nim, String courseCode) {
        krsDao.deleteKrs(nim, courseCode);
    }
}