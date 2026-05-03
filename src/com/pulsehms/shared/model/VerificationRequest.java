package com.pulsehms.shared.model;

import java.time.LocalDateTime;

public class VerificationRequest {

    private int requestID;
    private int doctorID;

    private String specialization;
    private String aboutMe;
    private String qualification;
    private double consultationFee;

    private String oldSpecialization;
    private String oldAboutMe;
    private String oldQualification;
    private double oldConsultationFee;

    private String requestStatus;
    private String rejectionReason;
    private LocalDateTime submittedDate;
    private Integer reviewedBy;
    private LocalDateTime reviewedDate;
    private String doctorName;
    public String getDoctorName()            { return doctorName; }
    public void setDoctorName(String name)   { this.doctorName = name; }
    public VerificationRequest() {}

    public VerificationRequest(int requestID, int doctorID,
                               String specialization, String aboutMe,
                               String qualification, double consultationFee,
                               String oldSpecialization, String oldAboutMe,
                               String oldQualification, double oldConsultationFee,
                               String requestStatus, String rejectionReason,
                               LocalDateTime submittedDate, Integer reviewedBy,
                               LocalDateTime reviewedDate) {
        this.requestID = requestID;
        this.doctorID = doctorID;
        this.specialization = specialization;
        this.aboutMe = aboutMe;
        this.qualification = qualification;
        this.consultationFee = consultationFee;
        this.oldSpecialization = oldSpecialization;
        this.oldAboutMe = oldAboutMe;
        this.oldQualification = oldQualification;
        this.oldConsultationFee = oldConsultationFee;
        this.requestStatus = requestStatus;
        this.rejectionReason = rejectionReason;
        this.submittedDate = submittedDate;
        this.reviewedBy = reviewedBy;
        this.reviewedDate = reviewedDate;
    }

    public int getRequestID()                     { return requestID; }
    public void setRequestID(int requestID)        { this.requestID = requestID; }

    public int getDoctorID()                       { return doctorID; }
    public void setDoctorID(int doctorID)          { this.doctorID = doctorID; }

    public String getSpecialization()              { return specialization; }
    public void setSpecialization(String s)        { this.specialization = s; }

    public String getAboutMe()                     { return aboutMe; }
    public void setAboutMe(String a)               { this.aboutMe = a; }

    public String getQualification()               { return qualification; }
    public void setQualification(String q)         { this.qualification = q; }

    public double getConsultationFee()             { return consultationFee; }
    public void setConsultationFee(double f)       { this.consultationFee = f; }

    public String getOldSpecialization()           { return oldSpecialization; }
    public void setOldSpecialization(String s)     { this.oldSpecialization = s; }

    public String getOldAboutMe()                  { return oldAboutMe; }
    public void setOldAboutMe(String a)            { this.oldAboutMe = a; }

    public String getOldQualification()            { return oldQualification; }
    public void setOldQualification(String q)      { this.oldQualification = q; }

    public double getOldConsultationFee()          { return oldConsultationFee; }
    public void setOldConsultationFee(double f)    { this.oldConsultationFee = f; }

    public String getRequestStatus()               { return requestStatus; }
    public void setRequestStatus(String s)         { this.requestStatus = s; }

    public String getRejectionReason()             { return rejectionReason; }
    public void setRejectionReason(String r)       { this.rejectionReason = r; }

    public LocalDateTime getSubmittedDate()        { return submittedDate; }
    public void setSubmittedDate(LocalDateTime d)  { this.submittedDate = d; }

    public Integer getReviewedBy()                 { return reviewedBy; }
    public void setReviewedBy(Integer r)           { this.reviewedBy = r; }

    public LocalDateTime getReviewedDate()         { return reviewedDate; }
    public void setReviewedDate(LocalDateTime d)   { this.reviewedDate = d; }

    public String getChangedFields() {
        StringBuilder sb = new StringBuilder();
        if (!equals(specialization, oldSpecialization)) sb.append("Specialization, ");
        if (!equals(qualification, oldQualification))   sb.append("Qualification, ");
        if (!equals(aboutMe, oldAboutMe))               sb.append("About Me, ");
        if (consultationFee != oldConsultationFee)      sb.append("Fee, ");
        if (!sb.isEmpty()) sb.setLength(sb.length() - 2);
        return sb.toString();
    }

    private boolean equals(String a, String b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }
}