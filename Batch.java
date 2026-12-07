/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

/**
 *
 * @author User
 */
public class Batch {
    
    private int batchStatus;
    private int batchName;

    Batch(int batchName, int batchStatus) {
        this.batchStatus = batchStatus;
        this.batchName = batchName;
    }

    public int getBatchStatus() {
        return batchStatus;
    }

    public int getBatchName() {
        return batchName;
    }

    public void setBatchStatus(int batchStatus) {
        this.batchStatus = batchStatus;
    }
}
