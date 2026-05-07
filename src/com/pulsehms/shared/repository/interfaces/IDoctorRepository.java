package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IDoctorRepository {
    Response<List<Doctor>> getAllDoctors();
    Response<List<Doctor>> searchDoctors(String query);
    Response<Doctor> addDoctor(Doctor doctor);
    Response<Doctor> updateDoctor(Doctor doctor);
    Response<Doctor> getDoctorByID(int doctorID);
    Response<List<String>> getSpecialities();
    Response<List<Doctor>> searchDoctors(String speciality, String name);
}