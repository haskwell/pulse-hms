package com.pulsehms.staff.service;

import com.pulsehms.shared.repository.*;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;

import java.util.List;

public class StaffService {

    AdmissionDischargeRepository admissionDischargeRepository = new AdmissionDischargeRepository();
    NurseRepository nurseRepository = new NurseRepository();
    NurseAssignmentRepository assignmentRepository = new NurseAssignmentRepository();

    public Response<List<Bed>> getAvailableBeds() {
        return admissionDischargeRepository.getAvailableBeds();
    }

    public Response<List<AdmissionDischargeRequest>> getPendingAdmissionDischargeRequests() {
        return admissionDischargeRepository.getPendingAdmissionDischargeRequests();
    }

    public Response<Void> processAdmissionRequest(int orderId, int bedId) {
        if (orderId <= 0)
            return new Response<>(false, "Invalid order ID", null);
        if (bedId <= 0)
            return new Response<>(false, "Invalid bed ID", null);
        
        return admissionDischargeRepository.processAdmissionRequest(orderId, bedId);
    }

    public Response<Void> processDischargeRequest(int orderId) {
        if (orderId <= 0)
            return new Response<>(false, "Invalid order ID", null);
        
        return admissionDischargeRepository.processDischargeRequest(orderId);
    }

    public Response<Void> rejectAdmissionDischargeRequest(int orderId) {
        if (orderId <= 0)
            return new Response<>(false, "Invalid order ID", null);
        
        return admissionDischargeRepository.rejectAdmissionDischargeRequest(orderId);
    }

    public Response<List<Nurse>> getAvailableNurses() {
        return nurseRepository.getAvailableNurses();
    }

    public Response<List<PatientWithBed>> getAdmittedPatientsWithoutNurse() {
        return assignmentRepository.getAdmittedPatientsWithoutNurse();
    }

    public Response<Void> assignNurseToPatient(int nurseId, int patientId, int bedId) {
        if (nurseId <= 0)
            return new Response<>(false, "Invalid nurse ID", null);
        if (patientId <= 0)
            return new Response<>(false, "Invalid patient ID", null);
        if (bedId <= 0)
            return new Response<>(false, "Invalid bed ID", null);

        return assignmentRepository.assignNurseToPatient(nurseId, patientId, bedId);
    }

    public Response<Void> removeNurseAssignment(int assignmentId) {
        if (assignmentId <= 0)
            return new Response<>(false, "Invalid assignment ID", null);

        return assignmentRepository.removeNurseAssignment(assignmentId);
    }
}
