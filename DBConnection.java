/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

import java.sql.DriverManager;
import java.sql.*;
/**
 *
 * @author User
 */
public class DBConnection {
    private static DBConnection dBController;
    private Connection connection;
    
    private DBConnection() throws ClassNotFoundException, SQLException{
         Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection("jdbc:mysql://localhost/ StudentManagement", "root", "12345");
    }
    
    public static DBConnection getInstance() throws ClassNotFoundException, SQLException{
        if(dBController==null){
            dBController=new DBConnection ();
        }
        return dBController;
    }
     public Connection getConnection(){
         return connection;
     }
}
