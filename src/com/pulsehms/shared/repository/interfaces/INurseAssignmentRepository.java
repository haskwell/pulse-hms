package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.NursePatientAssignment;
import com.pulsehms.shared.model.PatientWithBed;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface INurseAssignmentRepository {
    Response<List<PatientWithBed>> getMyAssignedPatientsAsPatient(int nurseId);
    Response<List<PatientWithBed>> getAdmittedPatientsWithoutNurse();
    Response<Void> assignNurseToPatient(int nurseId, int patientId, int bedId, int staffId);
    Response<List<NursePatientAssignment>> getMyAssignedPatients(int nurseId);
    Response<Void> removeNurseAssignment(int assignmentId);
}