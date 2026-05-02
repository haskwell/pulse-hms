package com.pulsehms.shared.model;

import java.time.LocalDate;

public class Patient extends User {
    private int patientID;
    private LocalDate dob;
    private String bloodGroup;
    private String address;
    private String city;
    private String emergencyName;
    private String emergencyPhone;
    private double heightCm;
    private double weightKg;
    private String allergies;
    private String diseases;
    private String medications;

    // Full Constructor
    public Patient(int userID, String username, String firstName, String lastName, String cnic,
                   String email, String phoneNumber, String password_hash,
                   String gender, String role, boolean isActive, boolean isLoggedIn,
                   int patientID, LocalDate dob, String bloodGroup, String address,
                   String city, String emergencyName, String emergencyPhone,
                   double heightCm, double weightKg, String allergies,
                   String diseases, String medications) {
        super(userID, username, firstName, lastName, cnic, email, phoneNumber,
                password_hash, gender, role, isActive);
        this.patientID = patientID;
        this.dob = dob;
        this.bloodGroup = bloodGroup;
        this.address = address;
        this.city = city;
        this.emergencyName = emergencyName;
        this.emergencyPhone = emergencyPhone;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.allergies = allergies;
        this.diseases = diseases;
        this.medications = medications;
    }

    public Patient() {
        super();
        setRole("Patient");
    }

    // Getters and Setters

    public int getPatientID() {
        return patientID;
    }

    public void setPatientID(int patientID) {
        this.patientID = patientID;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getEmergencyName() {
        return emergencyName;
    }

    public void setEmergencyName(String emergencyName) {
        this.emergencyName = emergencyName;
    }

    public String getEmergencyPhone() {
        return emergencyPhone;
    }

    public void setEmergencyPhone(String emergencyPhone) {
        this.emergencyPhone = emergencyPhone;
    }

    public double getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(double heightCm) {
        this.heightCm = heightCm;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getDiseases() {
        return diseases;
    }

    public void setDiseases(String diseases) {
        this.diseases = diseases;
    }

    public String getMedications() {
        return medications;
    }

    public void setMedications(String medications) {
        this.medications = medications;
    }
}