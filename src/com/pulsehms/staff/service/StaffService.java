package com.pulsehms.staff.service;

import com.pulsehms.staff.repository.StaffRepository;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;

import java.util.List;

public class StaffService {

    StaffRepository staffRepository = new StaffRepository();

    public Response<List<Bed>> getAvailableBeds() {
        return staffRepository.getAvailableBeds();
    }

    public Response<List<AdmissionDischargeRequest>> getPendingAdmissionDischargeRequests() {
        return staffRepository.getPendingAdmissionDischargeRequests();
    }

    public Response<Void> processAdmissionRequest(int orderId, int bedId) {
        if (orderId <= 0)
            return new Response<>(false, "Invalid order ID", null);
        if (bedId <= 0)
            return new Response<>(false, "Invalid bed ID", null);
        
        return staffRepository.processAdmissionRequest(orderId, bedId);
    }

    public Response<Void> processDischargeRequest(int orderId) {
        if (orderId <= 0)
            return new Response<>(false, "Invalid order ID", null);
        
        return staffRepository.processDischargeRequest(orderId);
    }

    public Response<Void> rejectAdmissionDischargeRequest(int orderId) {
        if (orderId <= 0)
            return new Response<>(false, "Invalid order ID", null);
        
        return staffRepository.rejectAdmissionDischargeRequest(orderId);
    }
}
