package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.Medicine;
import com.pulsehms.shared.model.Prescription;
import com.pulsehms.shared.model.PrescriptionDetail;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IPrescriptionRepository {
    Response<List<Medicine>> getAllMedicines();
    Response<Void> createPrescription(int appointmentId, List<PrescriptionDetail> prescriptionDetails, String notes);
    Response<Prescription> getPrescriptionByAppointment(int appointmentId);
    Response<List<PrescriptionDetail>> getPrescriptionDetails(int prescriptionId);
    Response<Void> updatePrescription(int prescriptionId, List<PrescriptionDetail> prescriptionDetails, String notes);
}