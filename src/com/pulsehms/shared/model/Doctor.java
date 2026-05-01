package com.pulsehms.shared.model;
public class Doctor extends User {
    private int doctorID;
    private int departmentID;
    private String specialization;
    private String aboutMe;
    private String qualification;
    private double rating;
    private double consultationFee;

    // Full Constructor
    public Doctor(int userID, String username, String firstName, String lastName, String cnic,
                  String email, String phoneNumber, String password_hash,
                  String gender, String role, boolean isActive, boolean isLoggedIn,
                  int doctorID, int departmentID, String specialization,
                  String aboutMe, String qualification, double rating, double consultationFee) {
        super(userID, username, firstName, lastName, cnic, email, phoneNumber,
                password_hash, gender, role, isActive);
        this.doctorID = doctorID;
        this.departmentID = departmentID;
        this.specialization = specialization;
        this.aboutMe = aboutMe;
        this.qualification = qualification;
        this.rating = rating;
        this.consultationFee = consultationFee;
    }

    public Doctor() {
        super();
    }

    // Getters and Setters

    public int getDoctorID() {
        return doctorID;
    }

    public void setDoctorID(int doctorID) {
        this.doctorID = doctorID;
    }

    public int getDepartmentID() {
        return departmentID;
    }

    public void setDepartmentID(int departmentID) {
        this.departmentID = departmentID;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getAboutMe() {
        return aboutMe;
    }

    public void setAboutMe(String aboutMe) {
        this.aboutMe = aboutMe;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }
}