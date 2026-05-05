package com.pulsehms.shared.model;

import java.time.LocalDate;

public class NursePatientAssignment {
    private int assignmentId;
    private int assignedBy;
    private int nurseId;
    private int patientId;
    private int bedId;
    private boolean isActive;
    private LocalDate startDate;
    private LocalDate endDate;

    // Additional fields for display purposes
    private String patientName;
    private String nurseName;
    private String bedLocation;
    private String assignedByName;

    public NursePatientAssignment() {}

    public NursePatientAssignment(int assignmentId, int assignedBy, int nurseId, int patientId, int bedId, 
                                boolean isActive, LocalDate startDate, LocalDate endDate) {
        this.assignmentId = assignmentId;
        this.assignedBy = assignedBy;
        this.nurseId = nurseId;
        this.patientId = patientId;
        this.bedId = bedId;
        this.isActive = isActive;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public int getAssignmentId() { return assignmentId; }
    public void setAssignmentId(int assignmentId) { this.assignmentId = assignmentId; }

    public int getAssignedBy() { return assignedBy; }
    public void setAssignedBy(int assignedBy) { this.assignedBy = assignedBy; }

    public int getNurseId() { return nurseId; }
    public void setNurseId(int nurseId) { this.nurseId = nurseId; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public int getBedId() { return bedId; }
    public void setBedId(int bedId) { this.bedId = bedId; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    // Additional display fields
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getNurseName() { return nurseName; }
    public void setNurseName(String nurseName) { this.nurseName = nurseName; }

    public String getBedLocation() { return bedLocation; }
    public void setBedLocation(String bedLocation) { this.bedLocation = bedLocation; }

    public String getAssignedByName() { return assignedByName; }
    public void setAssignedByName(String assignedByName) { this.assignedByName = assignedByName; }
}
