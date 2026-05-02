-- ================================================
-- DEPARTMENTS
-- ================================================
INSERT INTO DEPARTMENT (DEPARTMENT_NAME) VALUES
                                             ('Cardiology'),
                                             ('Neurology'),
                                             ('Pediatrics'),
                                             ('Orthopedics'),
                                             ('General Medicine');

-- ================================================
-- USERS
-- password_hash = '12345' (plain for dev purposes)
-- ================================================
INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE) VALUES

-- Admins
('admin.khan',     'Bilal',   'Khan',     '35202-1234567-1', 'bilal.khan@pulse.com',     '0300-1234567', '12345', 'Male',   'Admin',   1),

-- Doctors
('dr.ahmed',       'Kamran',  'Ahmed',    '35202-2345678-2', 'kamran.ahmed@pulse.com',   '0301-2345678', '12345', 'Male',   'Doctor',  1),
('dr.fatima',      'Fatima',  'Malik',    '35202-3456789-3', 'fatima.malik@pulse.com',   '0302-3456789', '12345', 'Female', 'Doctor',  1),
('dr.hassan',      'Hassan',  'Raza',     '35202-4567890-4', 'hassan.raza@pulse.com',    '0303-4567890', '12345', 'Male',   'Doctor',  1),

-- Nurses
('nurse.sana',     'Sana',    'Iqbal',    '35202-5678901-5', 'sana.iqbal@pulse.com',     '0304-5678901', '12345', 'Female', 'Nurse',   1),
('nurse.zara',     'Zara',    'Shah',     '35202-6789012-6', 'zara.shah@pulse.com',      '0305-6789012', '12345', 'Female', 'Nurse',   1),

-- Staff
('staff.omar',     'Omar',    'Farooq',   '35202-7890123-7', 'omar.farooq@pulse.com',    '0306-7890123', '12345', 'Male',   'Staff',   1),
('staff.nadia',    'Nadia',   'Hussain',  '35202-8901234-8', 'nadia.hussain@pulse.com',  '0307-8901234', '12345', 'Female', 'Staff',   1),

-- Patients
('patient.ali',    'Ali',     'Zafar',    '35202-9012345-9', 'ali.zafar@pulse.com',      '0308-9012345', '12345', 'Male',   'Patient', 1),
('patient.hina',   'Hina',    'Baig',     '35202-0123456-0', 'hina.baig@pulse.com',      '0309-0123456', '12345', 'Female', 'Patient', 1),
('patient.usman',  'Usman',   'Tariq',    '35202-1122334-1', 'usman.tariq@pulse.com',    '0310-1122334', '12345', 'Male',   'Patient', 1);

-- ================================================
-- DOCTORS  (USER_ID matches above inserts)
-- Assuming USER_IDs: admin=1, doctors=2,3,4, nurses=5,6, staff=7,8, patients=9,10,11
-- ================================================
INSERT INTO DOCTOR (USER_ID, DEPARTMENT_ID, SPECIALIZATION, ABOUT_ME, QUALIFICATION, RATING, CONSULTATION_FEE) VALUES
                                                                                                                   (2, 1, 'Cardiologist',    'Experienced heart specialist with 10+ years of practice.',  'MBBS, MD Cardiology',       4.50, 2000.00),
                                                                                                                   (3, 2, 'Neurologist',     'Specialist in brain and nervous system disorders.',          'MBBS, MD Neurology',        4.30, 2500.00),
                                                                                                                   (4, 3, 'Pediatrician',    'Dedicated to child healthcare and development.',             'MBBS, DCH Pediatrics',      4.70, 1500.00);

-- ================================================
-- NURSES
-- ================================================
INSERT INTO NURSE (USER_ID, DEPARTMENT_ID, SHIFT) VALUES
                                                      (5, 1, 'Morning'),
                                                      (6, 2, 'Evening');

-- ================================================
-- STAFF
-- ================================================
INSERT INTO STAFF (USER_ID, DEPARTMENT_ID, SHIFT) VALUES
                                                      (7, 4, 'Morning'),
                                                      (8, 5, 'Night');

-- ================================================
-- PATIENTS
-- ================================================
INSERT INTO PATIENT (USER_ID, DOB, BLOOD_GROUP, ADDRESS, CITY, EMERGENCY_NAME, EMERGENCY_PHONE, HEIGHT_CM, WEIGHT_KG, ALLERGIES, DISEASES, MEDICATIONS) VALUES
                                                                                                                                                            (9,  '1990-05-15', 'A+', '12 Gulberg Street',    'Lahore',     'Sara Zafar',   '0311-1234567', 175.00, 70.00, 'Penicillin',  'Hypertension',   'Amlodipine'),
                                                                                                                                                            (10, '1995-08-22', 'B-', '45 Model Town Road',   'Rawalpindi', 'Tariq Baig',   '0312-2345678', 162.00, 58.00, 'None',        'Asthma',         'Salbutamol Inhaler'),
                                                                                                                                                            (11, '1988-11-30', 'O+', '78 Satellite Town',    'Islamabad',  'Ayesha Tariq', '0313-3456789', 180.00, 85.00, 'Sulfa drugs', 'Type 2 Diabetes','Metformin');