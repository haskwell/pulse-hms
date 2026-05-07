package com.pulsehms.shared.util;

import com.pulsehms.auth.controller.AuthController;
import com.pulsehms.auth.service.AuthService;
import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.admin.service.AdminService;
import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.doctor.service.DoctorService;
import com.pulsehms.patient.controller.PatientController;
import com.pulsehms.patient.service.PatientService;
import com.pulsehms.nurse.controller.NurseController;
import com.pulsehms.nurse.service.NurseService;
import com.pulsehms.staff.controller.StaffController;
import com.pulsehms.staff.service.StaffService;
import com.pulsehms.shared.repository.repositories.*;
import com.pulsehms.shared.repository.interfaces.*;

public class AppFactory {

    private static final IAuthRepository authRepository
            = new AuthRepository();
    private static final IAdminRepository adminRepository
            = new AdminRepository();
    private static final IDoctorRepository doctorRepository
            = new DoctorRepository();
    private static final INurseRepository nurseRepository
            = new NurseRepository();
    private static final IStaffRepository staffRepository
            = new StaffRepository();
    private static final IPatientRepository patientRepository
            = new PatientRepository();
    private static final IAppointmentRepository appointmentRepository
            = new AppointmentRepository();
    private static final IDoctorSlotRepository doctorSlotRepository
            = new DoctorSlotRepository();
    private static final IVerificationRequestRepository verificationRequestRepository
            = new VerificationRequestRepository();
    private static final IAdmissionDischargeRepository admissionDischargeRepository
            = new AdmissionDischargeRepository();
    private static final INurseAssignmentRepository nurseAssignmentRepository
            = new NurseAssignmentRepository();
    private static final IPrescriptionRepository prescriptionRepository
            = new PrescriptionRepository();

    private static AuthService createAuthService() {
        return new AuthService(authRepository);
    }

    private static AdminService createAdminService() {
        return new AdminService(
                adminRepository,
                nurseRepository,
                staffRepository,
                doctorRepository,
                verificationRequestRepository,
                patientRepository
        );
    }

    private static DoctorService createDoctorService() {
        return new DoctorService(
                verificationRequestRepository,
                doctorSlotRepository,
                appointmentRepository,
                patientRepository,
                admissionDischargeRepository,
                prescriptionRepository
        );
    }

    private static PatientService createPatientService() {
        return new PatientService(
                patientRepository,
                doctorRepository,
                appointmentRepository,
                doctorSlotRepository
        );
    }

    private static NurseService createNurseService() {
        return new NurseService(nurseAssignmentRepository);
    }

    private static StaffService createStaffService() {
        return new StaffService(
                admissionDischargeRepository,
                nurseRepository,
                nurseAssignmentRepository
        );
    }

    public static AuthController createAuthController() {
        return new AuthController(createAuthService());
    }

    public static AdminController createAdminController() {
        return new AdminController(createAdminService());
    }

    public static DoctorController createDoctorController() {
        return new DoctorController(createDoctorService());
    }

    public static PatientController createPatientController() {
        return new PatientController(createPatientService());
    }

    public static NurseController createNurseController() {
        return new NurseController(createNurseService());
    }

    public static StaffController createStaffController() {
        return new StaffController(createStaffService());
    }

    private AppFactory() {}
}