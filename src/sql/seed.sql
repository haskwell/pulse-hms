-- =============================================
-- 1. USERS (Base table - 20 users)
-- =============================================
INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE) VALUES
                                                                                                                                   ('dr.ahmed', 'Ahmed', 'Khan', '35201-1234567-1', 'ahmed.khan@hospital.com', '+92-3001234567', 'hash_dr_ahmed_123', 'Male', 'Doctor', 1),
                                                                                                                                   ('dr.fatima', 'Fatima', 'Malik', '35202-2345678-2', 'fatima.malik@hospital.com', '+92-3012345678', 'hash_dr_fatima_456', 'Female', 'Doctor', 1),
                                                                                                                                   ('dr.ali', 'Ali', 'Raza', '35203-3456789-3', 'ali.raza@hospital.com', '+92-3023456789', 'hash_dr_ali_789', 'Male', 'Doctor', 1),
                                                                                                                                   ('dr.sana', 'Sana', 'Abbas', '35204-4567890-4', 'sana.abbas@hospital.com', '+92-3034567890', 'hash_dr_sana_012', 'Female', 'Doctor', 1),
                                                                                                                                   ('nurse.asma', 'Asma', 'Bibi', '35205-5678901-5', 'asma.bibi@hospital.com', '+92-3045678901', 'hash_nurse_asma_345', 'Female', 'Nurse', 1),
                                                                                                                                   ('nurse.rizwan', 'Rizwan', 'Ahmed', '35206-6789012-6', 'rizwan.ahmed@hospital.com', '+92-3056789012', 'hash_nurse_rizwan_678', 'Male', 'Nurse', 1),
                                                                                                                                   ('nurse.sadia', 'Sadia', 'Kausar', '35207-7890123-7', 'sadia.kausar@hospital.com', '+92-3067890123', 'hash_nurse_sadia_901', 'Female', 'Nurse', 1),
                                                                                                                                   ('patient.john', 'John', 'Smith', '35208-8901234-8', 'john.smith@gmail.com', '+92-3078901234', 'hash_patient_john_234', 'Male', 'Patient', 1),
                                                                                                                                   ('patient.sarah', 'Sarah', 'Johnson', '35209-9012345-9', 'sarah.johnson@gmail.com', '+92-3089012345', 'hash_patient_sarah_567', 'Female', 'Patient', 1),
                                                                                                                                   ('patient.michael', 'Michael', 'Brown', '35210-0123456-0', 'michael.brown@gmail.com', '+92-3090123456', 'hash_patient_michael_890', 'Male', 'Patient', 1),
                                                                                                                                   ('patient.emily', 'Emily', 'Davis', '35211-1234567-1', 'emily.davis@gmail.com', '+92-3101234567', 'hash_patient_emily_123', 'Female', 'Patient', 1),
                                                                                                                                   ('patient.david', 'David', 'Wilson', '35212-2345678-2', 'david.wilson@gmail.com', '+92-3112345678', 'hash_patient_david_456', 'Male', 'Patient', 1),
                                                                                                                                   ('patient.lisa', 'Lisa', 'Martinez', '35213-3456789-3', 'lisa.martinez@gmail.com', '+92-3123456789', 'hash_patient_lisa_789', 'Female', 'Patient', 1),
                                                                                                                                   ('patient.umar', 'Umar', 'Farooq', '35214-4567890-4', 'umar.farooq@gmail.com', '+92-3134567890', 'hash_patient_umar_012', 'Male', 'Patient', 1),
                                                                                                                                   ('patient.aisha', 'Aisha', 'Akhtar', '35215-5678901-5', 'aisha.akhtar@gmail.com', '+92-3145678901', 'hash_patient_aisha_345', 'Female', 'Patient', 1),
                                                                                                                                   ('staff.rahim', 'Rahim', 'Sheikh', '35216-6789012-6', 'rahim.sheikh@hospital.com', '+92-3156789012', 'hash_staff_rahim_678', 'Male', 'Staff', 1),
                                                                                                                                   ('staff.nadia', 'Nadia', 'Shah', '35217-7890123-7', 'nadia.shah@hospital.com', '+92-3167890123', 'hash_staff_nadia_901', 'Female', 'Staff', 1),
                                                                                                                                   ('patient.robert', 'Robert', 'Taylor', '35218-8901234-8', 'robert.taylor@gmail.com', '+92-3178901234', 'hash_patient_robert_234', 'Male', 'Patient', 1),
                                                                                                                                   ('patient.jennifer', 'Jennifer', 'Anderson', '35219-9012345-9', 'jennifer.anderson@gmail.com', '+92-3189012345', 'hash_patient_jennifer_567', 'Female', 'Patient', 1),
                                                                                                                                   ('patient.william', 'William', 'Thomas', '35220-0123456-0', 'william.thomas@gmail.com', '+92-3190123456', 'hash_patient_william_890', 'Male', 'Patient', 1);

-- =============================================
-- 2. DEPARTMENT
-- =============================================
INSERT INTO DEPARTMENT (DEPARTMENT_NAME) VALUES
                                             ('Cardiology'),
                                             ('Neurology'),
                                             ('Pediatrics'),
                                             ('Orthopedics'),
                                             ('Gynecology'),
                                             ('Dermatology'),
                                             ('Psychiatry'),
                                             ('Ophthalmology'),
                                             ('ENT'),
                                             ('General Medicine');

-- =============================================
-- 3. DOCTOR (Using USER_IDs 1-4)
-- =============================================
INSERT INTO DOCTOR (USER_ID, DEPARTMENT_ID, SPECIALIZATION, ABOUT_ME, QUALIFICATION, RATING, CONSULTATION_FEE) VALUES
                                                                                                                   (1, 1, 'Interventional Cardiologist', 'Senior cardiologist with 15 years of experience', 'MBBS, FCPS (Cardiology)', 4.8, 2500.00),
                                                                                                                   (2, 2, 'Neurologist', 'Expert in stroke and epilepsy management', 'MBBS, MD (Neurology), FRCP', 4.9, 3000.00),
                                                                                                                   (3, 3, 'Pediatrician', 'Specialized in child healthcare', 'MBBS, FCPS (Pediatrics)', 4.7, 2000.00),
                                                                                                                   (4, 4, 'Orthopedic Surgeon', 'Joint replacement specialist', 'MBBS, MS (Orthopedics)', 4.6, 3500.00);

-- =============================================
-- 4. NURSE (Using USER_IDs 5-7)
-- =============================================
INSERT INTO NURSE (USER_ID, DEPARTMENT_ID, SHIFT) VALUES
                                                      (5, 1, 'Morning'),
                                                      (6, 2, 'Evening'),
                                                      (7, 3, 'Night');

-- =============================================
-- 5. PATIENT (Using USER_IDs 8-15, 18-20 total 11 patients)
-- =============================================
INSERT INTO PATIENT (USER_ID, DOB, BLOOD_GROUP, ADDRESS, CITY, EMERGENCY_NAME, EMERGENCY_PHONE, HEIGHT_CM, WEIGHT_KG, ALLERGIES, DISEASES, MEDICATIONS) VALUES
                                                                                                                                                            (8, '1985-03-15', 'A+', '123 Main St', 'Karachi', 'Mary Smith', '+92-3211234567', 175.5, 80.2, 'Penicillin', 'Hypertension', 'Lisinopril'),
                                                                                                                                                            (9, '1990-07-22', 'O+', '456 Oak Ave', 'Lahore', 'James Johnson', '+92-3222345678', 165.0, 65.5, 'None', 'Diabetes Type 2', 'Metformin'),
                                                                                                                                                            (10, '1978-11-10', 'B+', '789 Pine Rd', 'Islamabad', 'Linda Brown', '+92-3233456789', 180.0, 85.0, 'Sulfa', 'Asthma', 'Albuterol'),
                                                                                                                                                            (11, '1995-02-28', 'AB-', '321 Elm St', 'Karachi', 'Jessica Davis', '+92-3244567890', 162.3, 58.0, 'Peanuts', 'None', 'None'),
                                                                                                                                                            (12, '1982-09-03', 'A-', '654 Maple Dr', 'Rawalpindi', 'Charles Wilson', '+92-3255678901', 178.0, 90.5, 'Codeine', 'Arthritis', 'Ibuprofen'),
                                                                                                                                                            (13, '1992-06-17', 'O-', '987 Cedar Ln', 'Lahore', 'Patricia Martinez', '+92-3266789012', 170.0, 72.0, 'Latex', 'Migraine', 'Sumatriptan'),
                                                                                                                                                            (14, '1988-12-25', 'B-', '147 Birch Way', 'Islamabad', 'Mohammad Farooq', '+92-3277890123', 172.0, 78.5, 'None', 'GERD', 'Omeprazole'),
                                                                                                                                                            (15, '2000-04-30', 'A+', '258 Spruce Ct', 'Karachi', 'Sana Akhtar', '+92-3288901234', 160.0, 55.0, 'Dust', 'Allergic Rhinitis', 'Cetirizine'),
                                                                                                                                                            (18, '1975-01-19', 'AB+', '369 Ash Blvd', 'Lahore', 'Maria Taylor', '+92-3299012345', 176.0, 82.0, 'Morphine', 'COPD', 'Tiotropium'),
                                                                                                                                                            (19, '1998-08-14', 'O+', '741 Willow St', 'Rawalpindi', 'Linda Anderson', '+92-3300123456', 168.0, 62.0, 'None', 'Anxiety', 'Sertraline'),
                                                                                                                                                            (20, '1980-05-21', 'B+', '852 Poplar Ave', 'Islamabad', 'Barbara Thomas', '+92-3311234567', 182.0, 95.0, 'Iodine', 'Hypothyroidism', 'Levothyroxine');

-- =============================================
-- 6. STAFF (Using USER_IDs 16-17)
-- =============================================
INSERT INTO STAFF (USER_ID, DEPARTMENT_ID, SHIFT) VALUES
                                                      (16, 1, 'Morning'),
                                                      (17, 2, 'Evening');

-- =============================================
-- 7. DOCTOR_SLOTS (Generate slots for next 7 days)
-- =============================================
INSERT INTO DOCTOR_SLOTS (DOCTOR_ID, START_TIME, END_TIME, DATE, IS_BOOKED) VALUES
-- Dr. Ahmed (ID 1) - Cardiology
(1, '09:00:00', '09:30:00', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 0),
(1, '09:30:00', '10:00:00', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 0),
(1, '10:00:00', '10:30:00', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 0),
(1, '11:00:00', '11:30:00', DATE_ADD(CURDATE(), INTERVAL 2 DAY), 1),
(1, '11:30:00', '12:00:00', DATE_ADD(CURDATE(), INTERVAL 2 DAY), 1),
(1, '14:00:00', '14:30:00', DATE_ADD(CURDATE(), INTERVAL 3 DAY), 0),

-- Dr. Fatima (ID 2) - Neurology
(2, '10:00:00', '10:30:00', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 0),
(2, '10:30:00', '11:00:00', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 0),
(2, '15:00:00', '15:30:00', DATE_ADD(CURDATE(), INTERVAL 2 DAY), 1),
(2, '15:30:00', '16:00:00', DATE_ADD(CURDATE(), INTERVAL 2 DAY), 0),
(2, '16:00:00', '16:30:00', DATE_ADD(CURDATE(), INTERVAL 3 DAY), 0),

-- Dr. Ali (ID 3) - Pediatrics
(3, '09:00:00', '09:30:00', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 1),
(3, '09:30:00', '10:00:00', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 1),
(3, '13:00:00', '13:30:00', DATE_ADD(CURDATE(), INTERVAL 2 DAY), 0),
(3, '13:30:00', '14:00:00', DATE_ADD(CURDATE(), INTERVAL 2 DAY), 0),
(3, '14:00:00', '14:30:00', DATE_ADD(CURDATE(), INTERVAL 3 DAY), 0),

-- Dr. Sana (ID 4) - Orthopedics
(4, '11:00:00', '11:30:00', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 0),
(4, '11:30:00', '12:00:00', DATE_ADD(CURDATE(), INTERVAL 2 DAY), 0),
(4, '16:00:00', '16:30:00', DATE_ADD(CURDATE(), INTERVAL 3 DAY), 1),
(4, '16:30:00', '17:00:00', DATE_ADD(CURDATE(), INTERVAL 3 DAY), 0);

-- =============================================
-- 8. VERIFICATION_REQUEST (All doctors verified)
-- =============================================
INSERT INTO VERIFICATION_REQUEST (DOCTOR_ID, SPECIALIZATION, ABOUT_ME, QUALIFICATION, REQUEST_STATUS, SUBMITTED_DATE, REVIEWED_BY, REVIEWED_DATE) VALUES
                                                                                                                                                      (1, 'Interventional Cardiologist', 'Senior cardiologist with 15 years of experience', 'MBBS, FCPS (Cardiology)', 'Approved', DATE_SUB(CURDATE(), INTERVAL 30 DAY), 16, DATE_SUB(CURDATE(), INTERVAL 28 DAY)),
                                                                                                                                                      (2, 'Neurologist', 'Expert in stroke and epilepsy management', 'MBBS, MD (Neurology), FRCP', 'Approved', DATE_SUB(CURDATE(), INTERVAL 25 DAY), 17, DATE_SUB(CURDATE(), INTERVAL 23 DAY)),
                                                                                                                                                      (3, 'Pediatrician', 'Specialized in child healthcare', 'MBBS, FCPS (Pediatrics)', 'Approved', DATE_SUB(CURDATE(), INTERVAL 20 DAY), 16, DATE_SUB(CURDATE(), INTERVAL 18 DAY)),
                                                                                                                                                      (4, 'Orthopedic Surgeon', 'Joint replacement specialist', 'MBBS, MS (Orthopedics)', 'Approved', DATE_SUB(CURDATE(), INTERVAL 15 DAY), 17, DATE_SUB(CURDATE(), INTERVAL 13 DAY));

-- =============================================
-- 9. APPOINTMENT (Create appointments for booked slots)
-- =============================================
INSERT INTO APPOINTMENT (SLOT_ID, DOCTOR_ID, PATIENT_ID, STATUS, TYPE, BOOKED_BY) VALUES
-- Slot ID 4 (Dr. Ahmed, Day 2, 11:00) - Patient John Smith (ID 1)
(4, 1, 1, 'Scheduled', 'In-Person', 1),
-- Slot ID 5 (Dr. Ahmed, Day 2, 11:30) - Patient Sarah Johnson (ID 2)
(5, 1, 2, 'Scheduled', 'Online', 1),
-- Slot ID 9 (Dr. Fatima, Day 2, 15:00) - Patient Michael Brown (ID 3)
(9, 2, 3, 'Completed', 'In-Person', 2),
-- Slot ID 12 (Dr. Ali, Day 1, 09:00) - Patient Emily Davis (ID 4)
(12, 3, 4, 'Scheduled', 'In-Person', 3),
-- Slot ID 13 (Dr. Ali, Day 1, 09:30) - Patient David Wilson (ID 5)
(13, 3, 5, 'Completed', 'Online', 3),
-- Slot ID 19 (Dr. Sana, Day 3, 16:00) - Patient Lisa Martinez (ID 6)
(19, 4, 6, 'Scheduled', 'In-Person', 4);

-- =============================================
-- 10. PAYMENT (For completed/scheduled appointments)
-- =============================================
INSERT INTO PAYMENT (APPOINTMENT_ID, AMOUNT, TYPE, DATE_CREATED) VALUES
                                                                     (2, 2500.00, 'Card', DATE_SUB(CURDATE(), INTERVAL 5 DAY)),
                                                                     (4, 2000.00, 'Cash', DATE_SUB(CURDATE(), INTERVAL 3 DAY)),
                                                                     (5, 2000.00, 'Online', DATE_SUB(CURDATE(), INTERVAL 2 DAY)),
                                                                     (1, 2500.00, 'Card', CURDATE()),
                                                                     (3, 3000.00, 'Online', CURDATE());

-- =============================================
-- 11. MEDICAL_RECORD (For patients with appointments)
-- =============================================
INSERT INTO MEDICAL_RECORD (PATIENT_ID, NOTES, TYPE, CREATED_BY) VALUES
                                                                     (1, 'Patient presents with chest pain. ECG normal.', 'Consultation', 1),
                                                                     (2, 'Follow-up for hypertension. BP controlled.', 'Consultation', 1),
                                                                     (3, 'MRI shows mild disc bulge.', 'Radiology', 2),
                                                                     (4, 'Routine checkup for child. Growth normal.', 'Consultation', 3),
                                                                     (5, 'Fever and cough. Prescribed antibiotics.', 'Consultation', 3),
                                                                     (6, 'Knee pain, X-ray ordered.', 'Consultation', 4);

-- =============================================
-- 12. MEDICAL_RECORD_DETAIL (Detailed content)
-- =============================================
INSERT INTO MEDICAL_RECORD_DETAIL (RECORD_ID, CONTENT) VALUES
                                                           (1, 'Patient complained of intermittent chest pain for 2 weeks. ECG showed normal sinus rhythm. Advised stress test.'),
                                                           (2, 'Blood pressure 125/85. Continue current medication. Follow up in 3 months.'),
                                                           (3, 'Lumbar spine MRI shows mild central disc protrusion at L4-L5. No significant nerve compression.'),
                                                           (4, 'Height: 110cm, Weight: 18kg. Vaccinations up to date. No developmental concerns.'),
                                                           (5, 'Temperature 101°F, mild wheezing. Prescribed amoxicillin and advised rest.'),
                                                           (6, 'X-ray ordered for left knee. Swelling observed. Advised rest and anti-inflammatory medication.');

-- =============================================
-- 13. BED (10 beds)
-- =============================================
INSERT INTO BED (LOCATION, STATUS) VALUES
                                       ('Ward A-101', 'Available'),
                                       ('Ward A-102', 'Occupied'),
                                       ('Ward B-201', 'Available'),
                                       ('Ward B-202', 'Occupied'),
                                       ('ICU-01', 'Available'),
                                       ('ICU-02', 'Maintenance'),
                                       ('Emergency-1', 'Occupied'),
                                       ('Emergency-2', 'Available'),
                                       ('Ward C-301', 'Available'),
                                       ('Ward C-302', 'Occupied');

-- =============================================
-- 14. NURSE_PATIENT_ASSIGNMENT (Active assignments)
-- =============================================
INSERT INTO NURSE_PATIENT_ASSIGNMENT (ASSIGNED_BY, NURSE_ID, PATIENT_ID, BED_ID, IS_ACTIVE, START_DATE, END_DATE) VALUES
                                                                                                                      (16, 1, 3, 2, 1, DATE_SUB(CURDATE(), INTERVAL 5 DAY), NULL),
                                                                                                                      (17, 2, 6, 4, 1, DATE_SUB(CURDATE(), INTERVAL 3 DAY), NULL),
                                                                                                                      (16, 3, 1, 7, 1, DATE_SUB(CURDATE(), INTERVAL 2 DAY), NULL),
                                                                                                                      (17, 1, 10, 10, 1, DATE_SUB(CURDATE(), INTERVAL 1 DAY), NULL);

-- =============================================
-- 15. ADMISSION_DISCHARGE_REQUEST
-- =============================================
INSERT INTO ADMISSION_DISCHARGE_REQUEST (PATIENT_ID, DOCTOR_ID, PROCESSED_BY, BED_ID, ORDER_TYPE, ORDER_STATUS, REQUESTED_AT, PROCESSED_AT) VALUES
                                                                                                                                                (3, 1, 16, 2, 'Admission', 'Approved', DATE_SUB(CURDATE(), INTERVAL 5 DAY), DATE_SUB(CURDATE(), INTERVAL 4 DAY)),
                                                                                                                                                (6, 4, 17, 4, 'Admission', 'Approved', DATE_SUB(CURDATE(), INTERVAL 3 DAY), DATE_SUB(CURDATE(), INTERVAL 2 DAY)),
                                                                                                                                                (1, 1, 16, 7, 'Admission', 'Approved', DATE_SUB(CURDATE(), INTERVAL 2 DAY), DATE_SUB(CURDATE(), INTERVAL 1 DAY)),
                                                                                                                                                (10, 2, 17, 10, 'Admission', 'Approved', DATE_SUB(CURDATE(), INTERVAL 1 DAY), CURDATE()),
                                                                                                                                                (8, 2, NULL, NULL, 'Discharge', 'Pending', DATE_SUB(CURDATE(), INTERVAL 1 DAY), NULL);

-- =============================================
-- 16. MEDICINE (Common medicines)
-- =============================================
INSERT INTO MEDICINE (NAME, BRAND_NAME, UNIT, POTENCY, STOCK_QUANTITY) VALUES
                                                                           ('Amoxicillin', 'Amoxil', 'capsule', '500mg', 500),
                                                                           ('Paracetamol', 'Panadol', 'tablet', '500mg', 1000),
                                                                           ('Lisinopril', 'Zestril', 'tablet', '10mg', 300),
                                                                           ('Metformin', 'Glucophage', 'tablet', '500mg', 450),
                                                                           ('Atorvastatin', 'Lipitor', 'tablet', '20mg', 400),
                                                                           ('Omeprazole', 'Prilosec', 'capsule', '20mg', 350),
                                                                           ('Ibuprofen', 'Brufen', 'tablet', '400mg', 600),
                                                                           ('Albuterol', 'Ventolin', 'inhaler', '90mcg', 150),
                                                                           ('Cetirizine', 'Zyrtec', 'tablet', '10mg', 500),
                                                                           ('Sertraline', 'Zoloft', 'tablet', '50mg', 250),
                                                                           ('Levothyroxine', 'Synthroid', 'tablet', '100mcg', 200),
                                                                           ('Sumatriptan', 'Imitrex', 'tablet', '50mg', 120),
                                                                           ('Tiotropium', 'Spiriva', 'capsule', '18mcg', 100),
                                                                           ('Amoxicillin', 'Moxikind', 'syrup', '125mg/5ml', 200),
                                                                           ('Azithromycin', 'Zithromax', 'tablet', '250mg', 350);

-- =============================================
-- 17. PRESCRIPTION (For completed appointments)
-- =============================================
INSERT INTO PRESCRIPTION (APPOINTMENT_ID, PRESCRIBED_AT, NOTES) VALUES
                                                                    (3, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'Take medication as prescribed. Follow up in 2 weeks.'),
                                                                    (5, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'Complete the full course. Rest and hydration advised.'),
                                                                    (2, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'Continue current medication schedule.');

-- =============================================
-- 18. PRESCRIPTION_DETAIL (Line items for prescriptions)
-- =============================================
-- Prescription 1 (Appointment ID 3 - Patient Michael Brown)
INSERT INTO PRESCRIPTION_DETAIL (PRES_ID, MEDICINE_ID, DOSAGE, FREQUENCY, DATE_START, DATE_END) VALUES
                                                                                                    (1, 7, '400mg', 'Every 8 hours as needed for pain', CURDATE(), DATE_ADD(CURDATE(), INTERVAL 7 DAY)),
                                                                                                    (1, 6, '20mg', 'Once daily before breakfast', CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY));

-- Prescription 2 (Appointment ID 5 - Patient David Wilson)
INSERT INTO PRESCRIPTION_DETAIL (PRES_ID, MEDICINE_ID, DOSAGE, FREQUENCY, DATE_START, DATE_END) VALUES
                                                                                                    (2, 1, '500mg', 'Every 12 hours for 7 days', DATE_SUB(CURDATE(), INTERVAL 3 DAY), DATE_ADD(CURDATE(), INTERVAL 4 DAY)),
                                                                                                    (2, 2, '500mg', 'Every 6 hours as needed for fever', DATE_SUB(CURDATE(), INTERVAL 3 DAY), DATE_ADD(CURDATE(), INTERVAL 4 DAY));

-- Prescription 3 (Appointment ID 2 - Patient Sarah Johnson)
INSERT INTO PRESCRIPTION_DETAIL (PRES_ID, MEDICINE_ID, DOSAGE, FREQUENCY, DATE_START, DATE_END) VALUES
                                                                                                    (3, 3, '10mg', 'Once daily', DATE_SUB(CURDATE(), INTERVAL 2 DAY), DATE_ADD(CURDATE(), INTERVAL 90 DAY)),
                                                                                                    (3, 5, '20mg', 'Once daily at bedtime', DATE_SUB(CURDATE(), INTERVAL 2 DAY), DATE_ADD(CURDATE(), INTERVAL 90 DAY));

-- Update the slot IS_BOOKED status to match appointments (though triggers should handle this, we'll ensure consistency)
UPDATE DOCTOR_SLOTS SET IS_BOOKED = 1 WHERE SLOT_ID IN (4,5,9,12,13,19);