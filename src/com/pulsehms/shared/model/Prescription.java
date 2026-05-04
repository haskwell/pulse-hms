package com.pulsehms.shared.model;

import java.time.LocalDateTime;

public class Prescription {
    private int presID;
    private int appointmentID;
    private LocalDateTime prescribedAt;
    private String notes;

    public Prescription() {
    }

    public Prescription(int presID, int appointmentID, LocalDateTime prescribedAt, String notes) {
        this.presID = presID;
        this.appointmentID = appointmentID;
        this.prescribedAt = prescribedAt;
        this.notes = notes;
    }

    public int getPresID() {
        return presID;
    }

    public void setPresID(int presID) {
        this.presID = presID;
    }

    public int getAppointmentID() {
        return appointmentID;
    }

    public void setAppointmentID(int appointmentID) {
        this.appointmentID = appointmentID;
    }

    public LocalDateTime getPrescribedAt() {
        return prescribedAt;
    }

    public void setPrescribedAt(LocalDateTime prescribedAt) {
        this.prescribedAt = prescribedAt;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
