package com.pulsehms.staff.service;

import com.pulsehms.shared.model.*;
import com.pulsehms.shared.repository.interfaces.*;
import com.pulsehms.shared.repository.repositories.*;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.util.List;

public class StaffService {

    private final IAdmissionDischargeRepository admissionDischargeRepository;
    private final INurseRepository nurseRepository;
    private final INurseAssignmentRepository assignmentRepository;

    public StaffService(IAdmissionDischargeRepository admissionDischargeRepository,
                        INurseRepository nurseRepository,
                        INurseAssignmentRepository assignmentRepository) {
        this.admissionDischargeRepository = admissionDischargeRepository;
        this.nurseRepository = nurseRepository;
        this.assignmentRepository = assignmentRepository;
    }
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
        assert Session.getCurrentStaff() != null;
        int staffId = Session.getCurrentStaff().getStaffID();
        return admissionDischargeRepository.processAdmissionRequest(orderId, bedId, staffId);
    }

    public Response<Void> processDischargeRequest(int orderId) {
        if (orderId <= 0)
            return new Response<>(false, "Invalid order ID", null);
        assert Session.getCurrentStaff() != null;
        int staffId = Session.getCurrentStaff().getStaffID();
        return admissionDischargeRepository.processDischargeRequest(orderId,staffId);
    }

    public Response<Void> rejectAdmissionDischargeRequest(int orderId) {
        if (orderId <= 0)
            return new Response<>(false, "Invalid order ID", null);
        assert Session.getCurrentStaff() != null;
        int staffId = Session.getCurrentStaff().getStaffID();
        return admissionDischargeRepository.rejectAdmissionDischargeRequest(orderId,staffId);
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
        assert Session.getCurrentStaff() != null;
        int staffId = Session.getCurrentStaff().getStaffID();
        return assignmentRepository.assignNurseToPatient(nurseId, patientId, bedId, staffId);
    }

    public Response<Void> removeNurseAssignment(int assignmentId) {
        if (assignmentId <= 0)
            return new Response<>(false, "Invalid assignment ID", null);

        return assignmentRepository.removeNurseAssignment(assignmentId);
    }
}
