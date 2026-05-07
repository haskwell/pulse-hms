package com.pulsehms.nurse.service;

import com.pulsehms.shared.model.*;
import com.pulsehms.shared.repository.interfaces.*;
import com.pulsehms.shared.repository.repositories.*;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.util.List;

public class NurseService {

    private final INurseAssignmentRepository assignmentRepository;

    public NurseService(INurseAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    public Response<List<NursePatientAssignment>> getMyAssignedPatients() {
        int nurseId = Session.getCurrentNurse().getNurseID();
        return assignmentRepository.getMyAssignedPatients(nurseId);
    }

    public Response<List<PatientWithBed>> getMyAssignedPatientsAsPatient() {
        int nurseId = Session.getCurrentNurse().getNurseID();
        return assignmentRepository.getMyAssignedPatientsAsPatient(nurseId);
    }
}
