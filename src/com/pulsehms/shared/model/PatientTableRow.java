package com.pulsehms.shared.model;

public class PatientTableRow {
    private int patientID;
    private String patientName;   // firstName + lastName from User
    private int age;              // calculated from Patient.dob
    private String gender;        // from User
    private String phone;         // from User
    private String day;           // from Appointment.date
    private String slot;          // from Appointment.time (START_TIME - END_TIME)

    // Constructor
    public PatientTableRow(int patientID, String patientName, int age,
                           String gender, String phone, String day, String slot) {
        this.patientID = patientID;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.day = day;
        this.slot = slot;
    }

    // Default Constructor
    public PatientTableRow() {}

    // Getters and Setters

    public int getPatientID() {
        return patientID;
    }

    public void setPatientID(int patientID) {
        this.patientID = patientID;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getSlot() {
        return slot;
    }

    public void setSlot(String slot) {
        this.slot = slot;
    }
}
