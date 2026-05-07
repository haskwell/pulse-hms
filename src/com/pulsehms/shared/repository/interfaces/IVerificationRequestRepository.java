package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.VerificationRequest;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IVerificationRequestRepository {
    Response<List<VerificationRequest>> getAllRequests();
    Response<List<VerificationRequest>> searchRequests(String query);
    Response<VerificationRequest> getRequestByID(int requestID);
    Response<Void> sendVerificationRequest(Doctor updatedDoctor, Doctor currentDoctor);
    Response<Void> approveRequest(int requestID, int adminID, int doctorID);
    Response<Void> rejectRequest(int requestID, int adminID, String reason);
    Response<List<VerificationRequest>> getUnseenVerificationRequests(int doctorID);
}