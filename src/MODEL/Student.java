/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODEL;

import MODEL.Person;
import MODEL.KRS;
import java.util.ArrayList;

/**
 *
 * @author pyade
 */
public class Student extends  Person{
    private String nim;
    private String studyProgress;
    private ArrayList<KRS> krsList;
    private int jumlahSks;
    
    public Student(String idCard, String name, String nim, String studyProgress, int jumlahSks){
        super(idCard, name);
        this.nim = nim;
        this.studyProgress = studyProgress;
        krsList = new ArrayList<>();
        this.jumlahSks = jumlahSks;
         
    }
    
    @Override
    
    public String toString(){
        return this.name;
    }
    public String getNIM(){
        return nim;  
    }
    public String getName(){
        return name;
    }
    public String getStudyProgress(){
        return studyProgress;
    }
    public int getJumlahSks(){
        return jumlahSks;
    }
    public void addKRS(KRS krs){
        krsList.add(krs);
    }
    

}