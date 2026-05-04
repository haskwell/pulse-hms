package com.pulsehms.shared.model;

import java.time.LocalDateTime;
import java.util.List;

public class MedicalRecord {

    private int recordId;
    private int patientId;
    private String title;
    private LocalDateTime createdAt;
    private List<MedicalRecordDetail> details;

    public MedicalRecord() {}

    public MedicalRecord(int patientId, String title) {
        this.patientId = patientId;
        this.title = title;
        this.createdAt = LocalDateTime.now();
    }

    public int getRecordId()                          { return recordId; }
    public int getPatientId()                         { return patientId; }
    public String getTitle()                          { return title; }
    public LocalDateTime getCreatedAt()               { return createdAt; }
    public List<MedicalRecordDetail> getDetails()     { return details; }

    public void setRecordId(int recordId)                        { this.recordId = recordId; }
    public void setPatientId(int patientId)                      { this.patientId = patientId; }
    public void setTitle(String title)                           { this.title = title; }
    public void setCreatedAt(LocalDateTime createdAt)            { this.createdAt = createdAt; }
    public void setDetails(List<MedicalRecordDetail> details)    { this.details = details; }

    @Override
    public String toString() {
        return "MedicalRecord{recordId=" + recordId + ", patientId=" + patientId +
                ", title='" + title + "', createdAt=" + createdAt + '}';
    }
}