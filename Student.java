/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

import java.util.Date;

/**
 *
 * @author User
 */
public class Student {

    private String studentID;
    private String studentNIC;
    private String studentName;
    private int prfMarks;
    private int dbmsMarks;
    private Date studentBirthday;
    private String studentAddress;

    Student() {

    }

    Student(String studentID) {
        this.studentID = studentID;
    }

    Student(String studentID, String studentNIC, String studentName, int prfMarks, int dbmsMarks, Date studentBirthday, String studentAddress) {
        set(studentID, studentNIC, studentName, prfMarks, dbmsMarks, studentBirthday, studentAddress);
    }

    public void set(String studentID, String studentNIC, String studentName, int prfMarks, int dbmsMarks, Date studentBirthday, String studentAddress) {
        setStudentId(studentID);
        setStudentNIC(studentNIC);
        setStudentName(studentName);
        setPRFMarks(prfMarks);
        setDBMSMarks(dbmsMarks);
        setBirthday(studentBirthday);
        setAddress(studentAddress);
    }

    public String toString() {
        return studentID + "," + studentNIC + "," + studentName + "," + prfMarks + "," + dbmsMarks + "," + new java.text.SimpleDateFormat("yyyy-MM-dd").format(studentBirthday) + "," + studentAddress+"\n";
    }

    public String getStudentId() {
        return studentID;
    }

    public String getStudentNIC() {
        return studentNIC;
    }

    public String getStudentName() {
        return studentName;
    }

    public Date getStudentBirthday() {
        return studentBirthday;
    }

    public String getStudentAddress() {
        return studentAddress;
    }

    public int getPrfMarks() {
        return prfMarks;
    }

    public int getdbmsMarks() {
        return dbmsMarks;
    }
   
    public void setStudentId(String studentID) {
        this.studentID = studentID;
    }

    public void setBirthday(Date studentBirthday) {
        this.studentBirthday = studentBirthday;
    }

    public void setAddress(String studentAddress) {
        this.studentAddress = studentAddress;
    }

    public void setStudentNIC(String studentNIC) {
        this.studentNIC = studentNIC;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setPRFMarks(int prfMarks) {
        this.prfMarks = prfMarks;
    }

    public void setDBMSMarks(int dbmsMarks) {
        this.dbmsMarks = dbmsMarks;
    }

    public int getBatchName() {
        return Integer.parseInt(studentID.substring(4, 7));
    }
}
