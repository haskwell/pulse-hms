package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.MedicalRecord;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IPatientRepository {
    Response<List<Patient>> getAllPatients();
    Response<List<Patient>> searchPatients(String query);
    Response<Void> addPatient(Patient patient);
    Response<Void> updatePatient(Patient patient);
    Response<List<Patient>> getPatients(int doctorId);
    Response<MedicalRecord> getMedicalRecord(int patientID);
    Response<Void> addMedicalRecordDetail(int patientID, String type, String content);
    Response<String> getPatientName(int patientId);
    Response<Patient> findPatientByCNIC(String cnic);
}