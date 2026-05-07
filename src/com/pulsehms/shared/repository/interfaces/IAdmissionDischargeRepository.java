package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.AdmissionDischargeRequest;
import com.pulsehms.shared.model.Bed;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IAdmissionDischargeRepository {
    Response<Void> submitAdmissionDischargeRequest(int patientId, String orderType, String reason, int doctorId);
    Response<List<AdmissionDischargeRequest>> getMyAdmissionDischargeRequests(int doctorId);
    Response<String> getPatientBedAssignment(int patientId);
    Response<List<AdmissionDischargeRequest>> getPendingAdmissionDischargeRequests();
    Response<List<Bed>> getAvailableBeds();
    Response<Void> processAdmissionRequest(int orderId, int bedId, int staffId);
    Response<Void> processDischargeRequest(int orderId, int staffId);
    Response<Void> rejectAdmissionDischargeRequest(int orderId, int staffId);
}