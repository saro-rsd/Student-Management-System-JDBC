 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

import java.sql.*;
/**
 *
 * @author User
 */
public class StudentController {
    public static boolean isBatchExist(int batchName) throws ClassNotFoundException, SQLException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("Select batch_name from batchDB");
        while(rst.next()){
            if(rst.getInt("batch_name")==batchName){
                return true;
            }
        }
        return false;
    }
    
    public static boolean isEnrollmentOpen(int batchName) throws ClassNotFoundException, SQLException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("Select * from batchDB");
        while(rst.next()){
            if(rst.getInt("batch_name")==batchName){
                if(rst.getInt("status")==1){
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isnicExist(String nic) throws ClassNotFoundException, SQLException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("Select nic from studentDB");
        while(rst.next()){
            if(rst.getString("nic").equalsIgnoreCase(nic)){
                return true;
            }
        }
        return false;
    }

    public static String newStudentID(int batchName,String lecMode) throws ClassNotFoundException, SQLException {
        int count=getCount(batchName);
        return lecMode.equals("ONLINE")?"OR24"+batchName+String.format("%03d",count+1):"PR24"+batchName+String.format("%03d",count+1);
    }
    
    public static int getCount(int batchName) throws SQLException, ClassNotFoundException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("Select student_id  from studentDB");
        int count=0;
        while(rst.next()){
            if(Integer.parseInt(rst.getString("student_id").substring(4,7))==batchName){
                count++;
            }
        }
        return count;
    }
   
    //PR24110180
    public static boolean isAdded(Student student) throws SQLException, ClassNotFoundException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        int res=stm.executeUpdate("Insert into StudentDB values('"+ student.getStudentId()
            + "','"  + student.getStudentNIC() 
            + "','" +  student.getStudentName()
            + "'," + student.getPrfMarks() 
            + "," + student.getdbmsMarks()
            + ",'" + new java.text.SimpleDateFormat("yyyy-MM-dd").format(student.getStudentBirthday()) 
            + "','" +student.getStudentAddress()+"')");
        return res>0;
    }
    
    public static boolean isUpdated(Student student) throws SQLException, ClassNotFoundException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
       int res = stm.executeUpdate("Update studentdb set nic='" + student.getStudentNIC()
        + "',name='" + student.getStudentName()
        + "',prf_marks=" + student.getPrfMarks()
        + ",dbms_marks=" + student.getdbmsMarks()
        + ",birthday='" + new java.text.SimpleDateFormat("yyyy-MM-dd").format(student.getStudentBirthday())
        + "',address='" + student.getStudentAddress()
        + "' where student_id='" + student.getStudentId() + "'");        
       return res>0;
    }
    
    public static boolean isIdExist(String student_id) throws SQLException, ClassNotFoundException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("Select student_id from studentdb");
        while(rst.next()){
            if(rst.getString("student_id").equals(student_id)){
                return true;
            }
        }
        return false;
    }
    
    public static Student searchStudent(String student_id) throws ClassNotFoundException, SQLException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("select * from studentdb where student_id = '"+student_id+"'");
        return rst.next()? new Student(rst.getString("student_id"),rst.getString("nic"),rst.getString("name"),rst.getInt("prf_marks"),rst.getInt("dbms_marks"),rst.getDate("birthday"),rst.getString("address")):null;
    }
    
    public static String gpaGenerate(int prfMarks, int dbmsMarks) {
        double prfGPAValue = marksToGPA(prfMarks);
        double dbmsGPAValue = marksToGPA(dbmsMarks);

        double avgGPA = (prfGPAValue + dbmsGPAValue) / 2;
        return String.format("%.3f", avgGPA);
    }
     
    public static double marksToGPA(int marks){
        if(marks >= 90 && marks <= 100) return 4.25;
        if(marks >= 80 && marks <= 89) return 4.00;
        if(marks >= 75 && marks <= 79) return 3.70;
        if(marks >= 70 && marks <= 74) return 3.30;
        if(marks >= 65 && marks <= 69) return 3.00;
        if(marks >= 60 && marks <= 64) return 2.70;
        if(marks >= 55 && marks <= 59) return 2.30;
        if(marks >= 50 && marks <= 54) return 2.00;
        if(marks >= 45 && marks <= 49) return 1.70;
        if(marks >= 40 && marks <= 44) return 1.30;
        if(marks >= 30 && marks <= 39) return 1.00;
        if(marks >= 20 && marks <= 29) return 0.70;
        return 0.0;
    }
    
    public static boolean isDeleted(String studentID) throws SQLException, ClassNotFoundException{
        Statement stm =DBConnection.getInstance().getConnection().createStatement();
        int res= stm.executeUpdate("delete from studentdb where student_id='"+studentID+"'");
        return res>0;
    }
    
    public static Student[] studentObject() throws SQLException, ClassNotFoundException{
        Student[] studentArray=new Student[0];
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("select * from studentdb");
        while(rst.next()){
            studentArray=extendArray(studentArray);
            studentArray[studentArray.length-1]=new Student(rst.getString("student_id"),rst.getString("nic"),rst.getString("name"),rst.getInt("prf_marks"),rst.getInt("dbms_marks"),rst.getDate("birthday"),rst.getString("address"));
        }
        return studentArray;
    }
    
    public static Student[] studentASCOrder() throws SQLException, ClassNotFoundException{
        Student[] studentArray=new Student[0];
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("select * from studentdb order by name");
        while(rst.next()){
            studentArray=extendArray(studentArray);
            studentArray[studentArray.length-1]=new Student(rst.getString("student_id"),rst.getString("nic"),rst.getString("name"),rst.getInt("prf_marks"),rst.getInt("dbms_marks"),rst.getDate("birthday"),rst.getString("address"));
        }
        return studentArray;
    }
    
    public static Student[] industryTrainingEligibility() throws SQLException, ClassNotFoundException{
        Student[] studentArray=new Student[0];
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("select * from studentdb where prf_marks>50 && dbms_marks>50");
        while(rst.next()){
            studentArray=extendArray(studentArray);
            studentArray[studentArray.length-1]=new Student(rst.getString("student_id"),rst.getString("nic"),rst.getString("name"),rst.getInt("prf_marks"),rst.getInt("dbms_marks"),rst.getDate("birthday"),rst.getString("address"));
        }
        return studentArray;
    }
    
    public static Student[] batchStudentReport(int batchName) throws SQLException, ClassNotFoundException{
        Student[] studentArray=new Student[0];
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        ResultSet rst=stm.executeQuery("select * from studentdb");
        while(rst.next()){
            if((Integer.parseInt(rst.getString("student_id").substring(4,7))==batchName)){
                studentArray=extendArray(studentArray);
                studentArray[studentArray.length-1]=new Student(rst.getString("student_id"),rst.getString("nic"),rst.getString("name"),rst.getInt("prf_marks"),rst.getInt("dbms_marks"),rst.getDate("birthday"),rst.getString("address"));
            }
        }
        return studentArray;
    }
    
    public static Student [] extendArray(Student studentArray[]){
        Student[] tempArray=new Student[studentArray.length+1];
        for (int i = 0; i < studentArray.length; i++) {
            tempArray[i]=studentArray[i];
        }
        return tempArray;
    }
    
    public static boolean isUpdateMarks(int marks,String student_id,String examType) throws SQLException, ClassNotFoundException{
        Statement stm=DBConnection.getInstance().getConnection().createStatement();
        int res=0;
        if(examType.equals("prf")){
            res=stm.executeUpdate("update studentdb set prf_marks="+marks+" where student_id='"+student_id+"'");
        }else if(examType.equals("dbms")){
            res=stm.executeUpdate("update studentdb set dbms_marks="+marks+" where student_id='"+student_id+"'");
        }
        return res>0;
    }
    
}



