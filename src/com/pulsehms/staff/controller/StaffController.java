package com.pulsehms.staff.controller;

import com.pulsehms.staff.service.StaffService;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;

import java.util.List;

public class StaffController {

    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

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

    public Response<List<Nurse>> getAvailableNurses() {
        return staffService.getAvailableNurses();
    }

    public Response<List<PatientWithBed>> getAdmittedPatientsWithoutNurse() {
        return staffService.getAdmittedPatientsWithoutNurse();
    }
    public Response<Void> assignNurseToPatient(int nurseId, int patientId, int bedId) {
        if (nurseId <= 0)
            return new Response<>(false, "Invalid nurse ID", null);
        if (patientId <= 0)
            return new Response<>(false, "Invalid patient ID", null);
        if (bedId <= 0)
            return new Response<>(false, "Invalid bed ID", null);

        return staffService.assignNurseToPatient(nurseId, patientId, bedId);
    }

    public Response<Void> removeNurseAssignment(int assignmentId) {
        if (assignmentId <= 0)
            return new Response<>(false, "Invalid assignment ID", null);

        return staffService.removeNurseAssignment(assignmentId);
    }
}
