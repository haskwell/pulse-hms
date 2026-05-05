package com.pulsehms.nurse.service;

import com.pulsehms.nurse.repository.NurseRepository;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;

import java.util.List;

public class NurseService {

    NurseRepository nurseRepository = new NurseRepository();

    public Response<List<NursePatientAssignment>> getMyAssignedPatients() {
        return nurseRepository.getMyAssignedPatients();
    }

    public Response<List<Nurse>> getAvailableNurses() {
        return nurseRepository.getAvailableNurses();
    }

    public Response<List<PatientWithBed>> getAdmittedPatientsWithoutNurse() {
        return nurseRepository.getAdmittedPatientsWithoutNurse();
    }

    public Response<List<PatientWithBed>> getMyAssignedPatientsAsPatient() {
        return nurseRepository.getMyAssignedPatientsAsPatient();
    }

    public Response<Void> assignNurseToPatient(int nurseId, int patientId, int bedId) {
        if (nurseId <= 0)
            return new Response<>(false, "Invalid nurse ID", null);
        if (patientId <= 0)
            return new Response<>(false, "Invalid patient ID", null);
        if (bedId <= 0)
            return new Response<>(false, "Invalid bed ID", null);
        
        return nurseRepository.assignNurseToPatient(nurseId, patientId, bedId);
    }

    public Response<Void> removeNurseAssignment(int assignmentId) {
        if (assignmentId <= 0)
            return new Response<>(false, "Invalid assignment ID", null);
        
        return nurseRepository.removeNurseAssignment(assignmentId);
    }
}
