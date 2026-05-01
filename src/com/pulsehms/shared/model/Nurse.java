package com.pulsehms.shared.model;
public class Nurse extends User {
    private int nurseID;
    private int departmentID;
    private String shift;

    // Full Constructor
    public Nurse(int userID, String username, String firstName, String lastName, String cnic,
                 String email, String phoneNumber, String password_hash,
                 String gender, String role, boolean isActive, boolean isLoggedIn,
                 int nurseID, int departmentID, String shift) {
        super(userID, username, firstName, lastName, cnic, email, phoneNumber,
                password_hash, gender, role, isActive);
        this.nurseID = nurseID;
        this.departmentID = departmentID;
        this.shift = shift;
    }

    public Nurse() {
        super();
    }

    // Getters and Setters

    public int getNurseID() {
        return nurseID;
    }

    public void setNurseID(int nurseID) {
        this.nurseID = nurseID;
    }

    public int getDepartmentID() {
        return departmentID;
    }

    public void setDepartmentID(int departmentID) {
        this.departmentID = departmentID;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }
}