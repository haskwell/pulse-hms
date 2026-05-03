package com.pulsehms.shared.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class DoctorSlot {
    private int slotID;
    private int doctorID;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate date;
    private boolean isBooked;

    // Default Constructor
    public DoctorSlot() {
    }

    // Full Constructor
    public DoctorSlot(int slotID, int doctorID, LocalTime startTime,
                      LocalTime endTime, LocalDate date, boolean isBooked) {
        this.slotID = slotID;
        this.doctorID = doctorID;
        this.startTime = startTime;
        this.endTime = endTime;
        this.date = date;
        this.isBooked = isBooked;
    }

    // Getters and Setters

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

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}