package com.pulsehms.staff.controller;

import com.pulsehms.staff.service.StaffService;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;

import java.util.List;

public class StaffController {

    StaffService staffService = new StaffService();

    public Response<List<Bed>> getAvailableBeds() {
        return staffService.getAvailableBeds();
    }

    public Response<List<AdmissionDischargeRequest>> getPendingAdmissionDischargeRequests() {
        return staffService.getPendingAdmissionDischargeRequests();
    }

    public Response<Void> processAdmissionRequest(int orderId, int bedId) {
        return staffService.processAdmissionRequest(orderId, bedId);
    }

    public Response<Void> processDischargeRequest(int orderId) {
        return staffService.processDischargeRequest(orderId);
    }

    public Response<Void> rejectAdmissionDischargeRequest(int orderId) {
        return staffService.rejectAdmissionDischargeRequest(orderId);
    }
}
