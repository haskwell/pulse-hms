package com.pulsehms.patient.controller;

import com.pulsehms.patient.service.PatientService;
import com.pulsehms.shared.model.User;
import com.pulsehms.util.Response;

public class PatientController {

    PatientService patientService = new PatientService();

    public Response<Void> registerPatient(
            String firstname, String lastname, String username, String cnic, String email, String phone,
            String gender, String dob, String bloodGroup,
            String address, String city,
            String emergencyName, String emergencyPhone,
            double height, double weight,
            String allergies, String diseases, String medications,
            String password) {

        // Required field validation
        if (firstname == null || firstname.trim().isEmpty())
            return new Response<>(false, "First name is required.", null);
        if (lastname == null || lastname.trim().isEmpty())
            return new Response<>(false, "Last name is required.", null);
        if (cnic == null || cnic.trim().isEmpty())
            return new Response<>(false, "CNIC is required.", null);
        if (email == null || email.trim().isEmpty())
            return new Response<>(false, "Email is required.", null);
        if (phone == null || phone.trim().isEmpty())
            return new Response<>(false, "Phone number is required.", null);
        if (gender == null || gender.trim().isEmpty())
            return new Response<>(false, "Gender is required.", null);
        if (dob == null || dob.trim().isEmpty())
            return new Response<>(false, "Date of birth is required.", null);
        if (emergencyName == null || emergencyName.trim().isEmpty())
            return new Response<>(false, "Emergency contact name is required.", null);
        if (emergencyPhone == null || emergencyPhone.trim().isEmpty())
            return new Response<>(false, "Emergency contact phone is required.", null);
        if (password == null || password.length() < 8)
            return new Response<>(false, "Password must be at least 8 characters long.", null);
        if(username == null || username.trim().isEmpty())
            return new Response<>(false, "Username is required.", null);
        Response<Void> serviceResponse = patientService.registerPatient(
                firstname, lastname, username, cnic, email, phone,
                gender, dob, bloodGroup,
                address, city,
                emergencyName, emergencyPhone,
                height, weight,
                allergies, diseases, medications,
                password
        );

        if (!serviceResponse.success())
            return new Response<>(false, serviceResponse.message(), null);

        return new Response<>(true, "Patient registered successfully.", null);
    }
}