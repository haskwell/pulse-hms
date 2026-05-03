package com.pulsehms.doctor.controller;

import com.pulsehms.doctor.service.DoctorService;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.util.Response;

public class DoctorController {

    DoctorService doctorService = new DoctorService();

    public Response<Void> sendProfileUpdateRequest(Doctor updatedDoctor) {

        // Validate input
        if (updatedDoctor.getSpecialization() == null || updatedDoctor.getSpecialization().isEmpty()) {
            return new Response<>(false, "Specialization cannot be empty", null);
        }
        if (updatedDoctor.getQualification() == null || updatedDoctor.getQualification().isEmpty()) {
            return new Response<>(false, "Qualifications cannot be empty", null);
        }
        if (updatedDoctor.getConsultationFee() < 0) {
            return new Response<>(false, "Consultation fee cannot be negative", null);
        }

        // Send update request to service
        return doctorService.updateDoctorProfile(updatedDoctor);
    }
}
