package com.pulsehms.nurse.service;

import com.pulsehms.shared.repository.*;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.util.List;

public class NurseService {

    NurseAssignmentRepository assignmentRepository = new NurseAssignmentRepository();

    public Response<List<NursePatientAssignment>> getMyAssignedPatients() {
        int nurseId = Session.getCurrentNurse().getNurseID();
        return assignmentRepository.getMyAssignedPatients(nurseId);
    }

    public Response<List<PatientWithBed>> getMyAssignedPatientsAsPatient() {
        int nurseId = Session.getCurrentNurse().getNurseID();
        return assignmentRepository.getMyAssignedPatientsAsPatient(nurseId);
    }
}
