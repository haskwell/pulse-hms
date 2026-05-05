package com.pulsehms.nurse.controller;

import com.pulsehms.nurse.service.NurseService;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;

import java.util.List;

public class NurseController {

    NurseService nurseService = new NurseService();

    public Response<List<NursePatientAssignment>> getMyAssignedPatients() {
        return nurseService.getMyAssignedPatients();
    }

    public Response<List<Nurse>> getAvailableNurses() {
        return nurseService.getAvailableNurses();
    }

    public Response<List<PatientWithBed>> getAdmittedPatientsWithoutNurse() {
        return nurseService.getAdmittedPatientsWithoutNurse();
    }

    public Response<List<PatientWithBed>> getMyAssignedPatientsForHistory() {
        return nurseService.getMyAssignedPatientsAsPatient();
    }

    public Response<Void> assignNurseToPatient(int nurseId, int patientId, int bedId) {
        if (nurseId <= 0)
            return new Response<>(false, "Invalid nurse ID", null);
        if (patientId <= 0)
            return new Response<>(false, "Invalid patient ID", null);
        if (bedId <= 0)
            return new Response<>(false, "Invalid bed ID", null);
        
        return nurseService.assignNurseToPatient(nurseId, patientId, bedId);
    }

    public Response<Void> removeNurseAssignment(int assignmentId) {
        if (assignmentId <= 0)
            return new Response<>(false, "Invalid assignment ID", null);
        
        return nurseService.removeNurseAssignment(assignmentId);
    }
}
