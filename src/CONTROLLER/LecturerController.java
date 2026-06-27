/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONTROLLER;
import DAO.LecturerDao;
import MODEL.Lecturer;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Asus
 */
public class LecturerController {
    private LecturerDao lecturerDao;

    public LecturerController() {
        this.lecturerDao = new LecturerDao();
    }

   
  public DefaultTableModel getLecturerTableModel() {
        java.util.List<MODEL.Lecturer> lecturers = lecturerDao.getAllLecturers();
        
        
        String[] columnNames = {"ID", "Nama", "NIK", "NIDN", "Keahlian"}; 
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        int idUrut = 1; 
        
        for (MODEL.Lecturer l : lecturers) {
            Object[] row = {
                idUrut++,           
                l.getName(),        
                l.getIdCard(),      
                l.getNIDM(),        
                l.getExpertise()    
            };
            tableModel.addRow(row);
        }
        return tableModel;
    }

    
    public void addLecturer(String idCard, String name, String nidn, String expertise) {
        Lecturer newLecturer = new Lecturer(idCard, name, nidn, expertise);
        lecturerDao.insertLecturer(newLecturer);
    }

    
    public void editLecturer(String idCard, String name, String nidn, String expertise) {
        Lecturer updatedLecturer = new Lecturer(idCard, name, nidn, expertise);
        lecturerDao.updateLecturer(updatedLecturer);
    }

    
    public void removeLecturer(String nidn) {
        lecturerDao.deleteLecturer(nidn);
    }
}