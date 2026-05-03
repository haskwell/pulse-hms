package com.pulsehms.shared.model;

import java.time.LocalDateTime;

public class Appointment {
    private int appointmentID;
    private int slotID;
    private int doctorID;
    private int patientID;
    private String status; // Scheduled, Completed, Cancelled, No-Show
    private String type;   // In-Person, Online
    private LocalDateTime bookedAt;
    private int bookedBy;
    private String doctorName;
    private String speciality;
    private String date;
    private String time;
    // Default Constructor
    public Appointment() {
    }

    // Full Constructor
    public Appointment(int appointmentID, int slotID, int doctorID, int patientID,
                       String status, String type, LocalDateTime bookedAt, int bookedBy,
                       String doctorName, String speciality, String date, String time) {
        this.appointmentID = appointmentID;
        this.slotID = slotID;
        this.doctorID = doctorID;
        this.patientID = patientID;
        this.status = status;
        this.type = type;
        this.bookedAt = bookedAt;
        this.bookedBy = bookedBy;
        this.doctorName = doctorName;
        this.speciality = speciality;
        this.date = date;
        this.time = time;
    }

    // Getters and Setters

    public int getAppointmentID() {
        return appointmentID;
    }

    public void setAppointmentID(int appointmentID) {
        this.appointmentID = appointmentID;
    }

    public int getSlotID() {
        return slotID;
    }

    public void setSlotID(int slotID) {
        this.slotID = slotID;
    }

    public int getDoctorID() {
        return doctorID;
    }

    public void setDoctorID(int doctorID) {
        this.doctorID = doctorID;
    }

    public int getPatientID() {
        return patientID;
    }

    public void setPatientID(int patientID) {
        this.patientID = patientID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public void setBookedAt(LocalDateTime bookedAt) {
        this.bookedAt = bookedAt;
    }

    public int getBookedBy() {
        return bookedBy;
    }

    public void setBookedBy(int bookedBy) {
        this.bookedBy = bookedBy;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}