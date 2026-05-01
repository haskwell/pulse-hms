package com.pulsehms.shared.model;

public class Staff extends User {
    private int staffID;
    private int departmentID;
    private String shift;

    // Full Constructor
    public Staff(int userID, String username, String firstName, String lastName, String cnic,
                 String email, String phoneNumber, String password_hash,
                 String gender, String role, boolean isActive, boolean isLoggedIn,
                 int staffID, int departmentID, String shift) {
        super(userID, username, firstName, lastName, cnic, email, phoneNumber,
                password_hash, gender, role, isActive);
        this.staffID = staffID;
        this.departmentID = departmentID;
        this.shift = shift;
    }

    public Staff() {
        super();
    }

    // Getters and Setters

    public int getStaffID() {
        return staffID;
    }

    public void setStaffID(int staffID) {
        this.staffID = staffID;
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