package com.pulsehms.shared.model;

import java.time.LocalDate;

public class PatientWithBed {
    private int patientId;
    private int userId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String bedLocation;
    private LocalDate dob;
    private String gender;
    
    public PatientWithBed() {}
    
    public PatientWithBed(int patientId, int userId, String firstName, String lastName, 
                         String phoneNumber, String bedLocation) {
        this.patientId = patientId;
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.bedLocation = bedLocation;
    }
    
    // Getters and Setters
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getBedLocation() { return bedLocation; }
    public void setBedLocation(String bedLocation) { this.bedLocation = bedLocation; }
    
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    // Convenience method for full name
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    // Convenience method for age calculation
    public int getAge() {
        if (dob == null) return 0;
        return java.time.Period.between(dob, java.time.LocalDate.now()).getYears();
    }
}
