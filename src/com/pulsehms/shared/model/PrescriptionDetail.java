package com.pulsehms.shared.model;

import java.time.LocalDate;

public class PrescriptionDetail {
    private int presDetailID;
    private int presID;
    private int medicineID;
    private String dosage;
    private String frequency;
    private LocalDate dateStart;
    private LocalDate dateEnd;
    
    private Medicine medicine;

    public PrescriptionDetail() {
    }

    public PrescriptionDetail(int presDetailID, int presID, int medicineID, String dosage, String frequency, LocalDate dateStart, LocalDate dateEnd) {
        this.presDetailID = presDetailID;
        this.presID = presID;
        this.medicineID = medicineID;
        this.dosage = dosage;
        this.frequency = frequency;
        this.dateStart = dateStart;
        this.dateEnd = dateEnd;
    }

    public int getPresDetailID() {
        return presDetailID;
    }

    public void setPresDetailID(int presDetailID) {
        this.presDetailID = presDetailID;
    }

    public int getPresID() {
        return presID;
    }

    public void setPresID(int presID) {
        this.presID = presID;
    }

    public int getMedicineID() {
        return medicineID;
    }

    public void setMedicineID(int medicineID) {
        this.medicineID = medicineID;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public LocalDate getDateStart() {
        return dateStart;
    }

    public void setDateStart(LocalDate dateStart) {
        this.dateStart = dateStart;
    }

    public LocalDate getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(LocalDate dateEnd) {
        this.dateEnd = dateEnd;
    }

    public Medicine getMedicine() {
        return medicine;
    }

    public void setMedicine(Medicine medicine) {
        this.medicine = medicine;
    }

    @Override
    public String toString() {
        return medicine != null ? medicine.getName() + " - " + dosage + " - " + frequency : "Unknown Medicine";
    }
}
