package com.pulsehms.shared.model;

import java.time.LocalDateTime;

public class AdmissionDischargeRequest {

    private int orderId;
    private int patientId;
    private int doctorId;
    private String orderType;   // Admission / Discharge
    private String orderStatus; // Pending / Approved / Rejected
    private LocalDateTime requestedAt;

    public AdmissionDischargeRequest(int orderId, int patientId, int doctorId,
                                     String orderType, String orderStatus,
                                     LocalDateTime requestedAt) {
        this.orderId = orderId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.orderType = orderType;
        this.orderStatus = orderStatus;
        this.requestedAt = requestedAt;
    }

    public int getOrderId() { return orderId; }
    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public String getOrderType() { return orderType; }
    public String getOrderStatus() { return orderStatus; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
}