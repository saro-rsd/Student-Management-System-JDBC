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
class BatchController {

   public static boolean isBatchExist(int batchName) throws SQLException, ClassNotFoundException{
       Statement stm=DBConnection.getInstance().getConnection().createStatement();
       Statement firstRowStatement=DBConnection.getInstance().getConnection().createStatement();
       Statement secondRowStatement=DBConnection.getInstance().getConnection().createStatement();
       ResultSet rst=stm.executeQuery("Select batch_name from batchdb");
       ResultSet firstRow=firstRowStatement.executeQuery("SELECT * FROM batchdb ORDER BY batch_name ASC LIMIT 1");
       ResultSet lastRow=secondRowStatement.executeQuery("SELECT * FROM batchdb ORDER BY batch_name DESC LIMIT 1");
       while(rst.next()&&firstRow.next()&&lastRow.next()){
           if(batchName==rst.getInt("batch_name")&&(batchName<(firstRow.getInt("batch_name")))){
               return false;
           }
       }
       return true;
   }
   
   public static boolean isAdded(int batchName) throws SQLException, ClassNotFoundException{
       Statement stm=DBConnection.getInstance().getConnection().createStatement();
       int rst=stm.executeUpdate("Insert into batchdb values("+batchName+",1"+")");
       return rst>0;
   }
   
   public static Batch searchBatch(int batchName) throws SQLException, ClassNotFoundException{
       Statement stm=DBConnection.getInstance().getConnection().createStatement();
       ResultSet rst=stm.executeQuery("select * from batchdb");
       return rst.next()?new Batch(rst.getInt("batch_name"),rst.getInt("status")):null;
   }
   
   public static boolean isEnrollmentOpen(int batchName) throws SQLException, ClassNotFoundException{
       Statement stm=DBConnection.getInstance().getConnection().createStatement();
       ResultSet rst=stm.executeQuery("select * from batchdb");
       while(rst.next()){
           if(rst.getInt("batch_name")==batchName){
               if(rst.getInt("status")==1){
                   return true;
               }
           }
       }
       return false;
   }
   
   public static Batch[] batchObject() throws SQLException, ClassNotFoundException{
       Batch[] batchArray=new Batch[0];
       Statement stm=DBConnection.getInstance().getConnection().createStatement();
       ResultSet rst=stm.executeQuery("select * from batchdb");
       while(rst.next()){
           batchArray=extendArray(batchArray);
           batchArray[batchArray.length-1]=new Batch(rst.getInt("batch_name"),rst.getInt("status"));
       }
       return batchArray;
   }
   
   public static Batch[] extendArray(Batch[] batchArray){
       Batch[] tempBatchArray=new Batch[batchArray.length+1];
       for(int i=0;i<batchArray.length;i++){
           tempBatchArray[i]=batchArray[i];
       }
       return tempBatchArray;
   }
}
//105,0
//106, 0
//107, 0
//108, 0
//109, 1
//110, 1
