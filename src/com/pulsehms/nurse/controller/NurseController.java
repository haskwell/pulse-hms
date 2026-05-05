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

    public Response<List<PatientWithBed>> getMyAssignedPatientsForHistory() {
        return nurseService.getMyAssignedPatientsAsPatient();
    }
}
