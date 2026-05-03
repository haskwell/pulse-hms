package com.pulsehms.doctor.service;

import com.pulsehms.doctor.repository.DoctorRepository;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

public class DoctorService {

    DoctorRepository doctorRepository = new DoctorRepository();

    public Response<Void> updateDoctorProfile(Doctor updatedDoctor) {
        Doctor currentDoctor = Session.getCurrentDoctor();
        return doctorRepository.sendVerificationRequest(updatedDoctor, currentDoctor);
    }
}
