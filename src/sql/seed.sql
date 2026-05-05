-- ============================================================
-- SEED DATA - Hospital Management System
-- ============================================================

-- ------------------------------------------------------------
-- DEPARTMENT (5)
-- ------------------------------------------------------------
INSERT INTO DEPARTMENT (DEPARTMENT_NAME) VALUES
('Cardiology'),
('Neurology'),
('Orthopedics'),
('Pediatrics'),
('General Medicine');


-- ------------------------------------------------------------
-- USERS (25 total: 1 Admin, 5 Doctors, 5 Nurses, 5 Staff, 9 Patients)
-- USER_ID assignment (AUTO_INCREMENT):
--   1        = admin
--   2-6      = doctors
--   7-11     = nurses
--   12-16    = staff
--   17-25    = patients
-- ------------------------------------------------------------
INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE) VALUES
-- Admin
('admin',    'Ahmed',   'Khan',      '35202-1234567-1', 'admin@hospital.com',            '0300-1234567', '12345678', 'Male',   'Admin',   1),
-- Doctors
('doctor',   'Bilal',   'Malik',     '35202-2345678-2', 'bilal.malik@hospital.com',      '0301-2345678', '12345678', 'Male',   'Doctor',  1),
('doctor1',  'Sara',    'Ahmed',     '35202-3456789-3', 'sara.ahmed@hospital.com',       '0302-3456789', '12345678', 'Female', 'Doctor',  1),
('doctor2',  'Usman',   'Raza',      '35202-4567890-4', 'usman.raza@hospital.com',       '0303-4567890', '12345678', 'Male',   'Doctor',  1),
('doctor3',  'Fatima',  'Siddiqui',  '35202-5678901-5', 'fatima.siddiqui@hospital.com',  '0304-5678901', '12345678', 'Female', 'Doctor',  1),
('doctor4',  'Hassan',  'Qureshi',   '35202-6789012-6', 'hassan.qureshi@hospital.com',   '0305-6789012', '12345678', 'Male',   'Doctor',  1),
-- Nurses
('nurse',    'Ayesha',  'Nawaz',     '35202-7890123-7', 'ayesha.nawaz@hospital.com',     '0306-7890123', '12345678', 'Female', 'Nurse',   1),
('nurse1',   'Zara',    'Hussain',   '35202-8901234-8', 'zara.hussain@hospital.com',     '0307-8901234', '12345678', 'Female', 'Nurse',   1),
('nurse2',   'Sana',    'Iqbal',     '35202-9012345-9', 'sana.iqbal@hospital.com',       '0308-9012345', '12345678', 'Female', 'Nurse',   1),
('nurse3',   'Rabia',   'Khalid',    '35201-0123456-1', 'rabia.khalid@hospital.com',     '0309-0123456', '12345678', 'Female', 'Nurse',   1),
('nurse4',   'Maria',   'Aziz',      '35201-1234560-2', 'maria.aziz@hospital.com',       '0310-1234560', '12345678', 'Female', 'Nurse',   1),
-- Staff
('staff',    'Tariq',   'Mehmood',   '35201-2345671-3', 'tariq.mehmood@hospital.com',    '0311-2345671', '12345678', 'Male',   'Staff',   1),
('staff1',   'Kamran',  'Baig',      '35201-3456782-4', 'kamran.baig@hospital.com',      '0312-3456782', '12345678', 'Male',   'Staff',   1),
('staff2',   'Imran',   'Sheikh',    '35201-4567893-5', 'imran.sheikh@hospital.com',      '0313-4567893', '12345678', 'Male',   'Staff',   1),
('staff3',   'Nadia',   'Farooq',    '35201-5678904-6', 'nadia.farooq@hospital.com',     '0314-5678904', '12345678', 'Female', 'Staff',   1),
('staff4',   'Asad',    'Mirza',     '35201-6789015-7', 'asad.mirza@hospital.com',       '0315-6789015', '12345678', 'Male',   'Staff',   1),
-- Patients
('patient',  'Rizwan',  'Ali',       '35201-7890126-8', 'rizwan.ali@gmail.com',          '0316-7890126', '12345678', 'Male',   'Patient', 1),
('patient1', 'Hina',    'Javed',     '35201-8901237-9', 'hina.javed@gmail.com',          '0317-8901237', '12345678', 'Female', 'Patient', 1),
('patient2', 'Omar',    'Farhan',    '35201-9012348-1', 'omar.farhan@gmail.com',         '0318-9012348', '12345678', 'Male',   'Patient', 1),
('patient3', 'Laila',   'Naseer',    '35200-0123459-2', 'laila.naseer@gmail.com',        '0319-0123459', '12345678', 'Female', 'Patient', 1),
('patient4', 'Shahid',  'Awan',      '35200-1234560-3', 'shahid.awan@gmail.com',         '0320-1234560', '12345678', 'Male',   'Patient', 1),
('patient5', 'Noor',    'Butt',      '35200-2345671-4', 'noor.butt@gmail.com',           '0321-2345671', '12345678', 'Female', 'Patient', 1),
('patient6', 'Waqas',   'Chaudhry',  '35200-3456782-5', 'waqas.chaudhry@gmail.com',      '0322-3456782', '12345678', 'Male',   'Patient', 1),
('patient7', 'Sadia',   'Rehman',    '35200-4567893-6', 'sadia.rehman@gmail.com',        '0323-4567893', '12345678', 'Female', 'Patient', 1),
('patient8', 'Faisal',  'Zafar',     '35200-5678904-7', 'faisal.zafar@gmail.com',        '0324-5678904', '12345678', 'Male',   'Patient', 1);


-- ------------------------------------------------------------
-- DOCTOR (5) — USER_IDs 2-6, DEPARTMENT_IDs 1-5
-- ------------------------------------------------------------
INSERT INTO DOCTOR (USER_ID, DEPARTMENT_ID, SPECIALIZATION, ABOUT_ME, QUALIFICATION, RATING, CONSULTATION_FEE) VALUES
(2, 1, 'Interventional Cardiology',  'Experienced cardiologist with 10 years in cardiac care and interventional procedures.',       'MBBS, FCPS Cardiology',          4.50, 2000.00),
(3, 2, 'Clinical Neurology',         'Specialist in neurological disorders, stroke management, and epilepsy treatment.',            'MBBS, FCPS Neurology',           4.20, 2500.00),
(4, 3, 'Joint Replacement Surgery',  'Orthopedic surgeon specializing in knee and hip replacements with a 95% success rate.',       'MBBS, FCPS Orthopedics',         4.70, 3000.00),
(5, 4, 'Neonatal Pediatrics',        'Dedicated to child health and neonatal care with over 8 years of pediatric experience.',      'MBBS, DCH, FCPS Pediatrics',     4.80, 1500.00),
(6, 5, 'Internal Medicine',          'General medicine specialist focused on chronic disease management and preventive care.',       'MBBS, MRCP',                     4.10, 1200.00);


-- ------------------------------------------------------------
-- NURSE (5) — USER_IDs 7-11
-- ------------------------------------------------------------
INSERT INTO NURSE (USER_ID, DEPARTMENT_ID, SHIFT) VALUES
(7,  1, 'Morning'),
(8,  2, 'Evening'),
(9,  3, 'Night'),
(10, 4, 'Morning'),
(11, 5, 'Evening');


-- ------------------------------------------------------------
-- STAFF (5) — USER_IDs 12-16
-- ------------------------------------------------------------
INSERT INTO STAFF (USER_ID, DEPARTMENT_ID, SHIFT) VALUES
(12, 1, 'Morning'),
(13, 2, 'Evening'),
(14, 3, 'Night'),
(15, 4, 'Morning'),
(16, 5, 'Evening');


-- ------------------------------------------------------------
-- PATIENT (9) — USER_IDs 17-25
-- ------------------------------------------------------------
INSERT INTO PATIENT (USER_ID, DOB, BLOOD_GROUP, ADDRESS, CITY, EMERGENCY_NAME, EMERGENCY_PHONE, HEIGHT_CM, WEIGHT_KG, ALLERGIES, DISEASES, MEDICATIONS) VALUES
(17, '1990-05-15', 'A+',  'House 12, Street 4, G-9',        'Islamabad',  'Ali Khan',       '0300-9876543', 175.00, 75.00, 'Penicillin',  'Hypertension',      'Lisinopril'),
(18, '1985-08-22', 'B+',  'House 5, Block D, Gulberg',      'Lahore',     'Javed Iqbal',    '0301-8765432', 162.00, 58.00,  NULL,         'Diabetes Type 2',   'Metformin'),
(19, '1995-03-10', 'O+',  'Flat 3, Clifton Block 7',        'Karachi',    'Farhan Ahmed',   '0302-7654321', 180.00, 82.00, 'Sulfa drugs',  NULL,                NULL),
(20, '1978-11-30', 'AB-', 'House 8, F-7/2',                 'Islamabad',  'Naseer Ul Haq',  '0303-6543210', 158.00, 65.00,  NULL,         'Asthma',            'Salbutamol inhaler'),
(21, '2000-07-19', 'A-',  'Plot 22, Phase 5, DHA',          'Lahore',     'Awan Zubair',    '0304-5432109', 170.00, 68.00, 'Aspirin',      NULL,                NULL),
(22, '1992-12-05', 'B-',  'House 44, Model Town',           'Lahore',     'Butt Nadeem',    '0305-4321098', 155.00, 52.00,  NULL,         'Migraine',          'Sumatriptan'),
(23, '1988-04-25', 'O-',  'Street 9, Hayatabad',            'Peshawar',   'Chaudhry Asif',  '0306-3210987', 178.00, 90.00, 'Latex',       'Obesity',            NULL),
(24, '2005-09-14', 'AB+', 'House 3, Satellite Town',        'Rawalpindi', 'Rehman Pervaiz', '0307-2109876', 152.00, 45.00,  NULL,          NULL,                NULL),
(25, '1975-01-28', 'A+',  'House 67, Johar Town',           'Lahore',     'Zafar Maqsood',  '0308-1098765', 172.00, 88.00, 'NSAIDs',      'Arthritis',         'Ibuprofen');


-- ------------------------------------------------------------
-- MEDICINE (20)
-- ------------------------------------------------------------
INSERT INTO MEDICINE (NAME, BRAND_NAME, UNIT, POTENCY, STOCK_QUANTITY) VALUES
('Paracetamol',      'Panadol',       'tablet',    '500mg',     500),
('Amoxicillin',      'Amoxil',        'capsule',   '500mg',     200),
('Metformin',        'Glucophage',    'tablet',    '500mg',     300),
('Lisinopril',       'Zestril',       'tablet',    '10mg',      150),
('Atorvastatin',     'Lipitor',       'tablet',    '20mg',      180),
('Omeprazole',       'Losec',         'capsule',   '20mg',      250),
('Salbutamol',       'Ventolin',      'syrup',     '2mg/5ml',   100),
('Ibuprofen',        'Brufen',        'tablet',    '400mg',     400),
('Ciprofloxacin',    'Cipro',         'tablet',    '500mg',     120),
('Diazepam',         'Valium',        'tablet',    '5mg',        80),
('Metronidazole',    'Flagyl',        'tablet',    '400mg',     200),
('Azithromycin',     'Zithromax',     'tablet',    '250mg',     150),
('Insulin Glargine', 'Lantus',        'injection', '100IU/ml',   60),
('Amlodipine',       'Norvasc',       'tablet',    '5mg',       220),
('Cetirizine',       'Zyrtec',        'tablet',    '10mg',      300),
('Sumatriptan',      'Imitrex',       'tablet',    '50mg',       90),
('Prednisolone',     'Deltacortril',  'tablet',    '5mg',       170),
('Clopidogrel',      'Plavix',        'tablet',    '75mg',      130),
('Pantoprazole',     'Protonix',      'tablet',    '40mg',      210),
('Ondansetron',      'Zofran',        'tablet',    '4mg',       160);


-- ------------------------------------------------------------
-- BED (20)
-- ------------------------------------------------------------
INSERT INTO BED (LOCATION, STATUS) VALUES
('Ward A - Room 101', 'Available'),
('Ward A - Room 102', 'Available'),
('Ward A - Room 103', 'Occupied'),
('Ward A - Room 104', 'Available'),
('Ward A - Room 105', 'Maintenance'),
('Ward B - Room 201', 'Available'),
('Ward B - Room 202', 'Occupied'),
('Ward B - Room 203', 'Available'),
('Ward B - Room 204', 'Available'),
('Ward B - Room 205', 'Available'),
('Ward C - Room 301', 'Occupied'),
('Ward C - Room 302', 'Available'),
('Ward C - Room 303', 'Available'),
('Ward C - Room 304', 'Maintenance'),
('Ward C - Room 305', 'Available'),
('ICU - Bed 1',       'Occupied'),
('ICU - Bed 2',       'Available'),
('ICU - Bed 3',       'Available'),
('ICU - Bed 4',       'Occupied'),
('ICU - Bed 5',       'Available');

-- ------------------------------------------------------------
-- MEDICAL_RECORD
-- ------------------------------------------------------------
INSERT INTO MEDICAL_RECORD (PATIENT_ID, TITLE, CREATED_AT) VALUES
-- Patient 1: Rizwan Ali (Hypertension)
(1, 'Initial Hypertension Assessment',          '2024-01-10 09:00:00'),
(1, 'Hypertension Follow-Up Visit',             '2024-04-15 10:30:00'),
-- Patient 2: Hina Javed (Diabetes Type 2)
(2, 'Diabetes Type 2 Diagnosis & Workup',       '2024-02-05 11:00:00'),
(2, 'Quarterly Diabetes Review',                '2024-05-20 09:45:00'),
-- Patient 3: Omar Farhan (No chronic illness)
(3, 'General Health Checkup',                   '2024-03-12 08:30:00'),
(3, 'Acute Fever & Throat Infection Visit',     '2024-06-08 14:00:00'),
-- Patient 4: Laila Naseer (Asthma)
(4, 'Asthma Initial Evaluation',                '2024-01-22 10:00:00'),
(4, 'Asthma Exacerbation Follow-Up',            '2024-07-03 11:15:00'),
-- Patient 5: Shahid Awan (No chronic illness)
(5, 'Pre-Employment Medical Examination',       '2024-02-18 09:00:00'),
(5, 'Minor Sports Injury Consultation',         '2024-05-30 16:00:00'),
-- Patient 6: Noor Butt (Migraine)
(6, 'Migraine Diagnosis & Initial Treatment',   '2024-03-07 12:00:00'),
(6, 'Neurological Follow-Up for Migraine',      '2024-08-14 10:00:00'),
-- Patient 7: Waqas Chaudhry (Obesity)
(7, 'Obesity Management Consultation',          '2024-04-01 09:30:00'),
(7, 'Weight Management Progress Review',        '2024-09-10 11:00:00'),
-- Patient 8: Sadia Rehman (No chronic illness)
(8, 'Routine Annual Physical Examination',      '2024-05-05 08:00:00'),
(8, 'Gastrointestinal Complaint Visit',         '2024-10-22 13:30:00'),
-- Patient 9: Faisal Zafar (Arthritis)
(9, 'Rheumatoid Arthritis Assessment',          '2024-06-18 10:00:00'),
(9, 'Arthritis Pain Management Follow-Up',      '2024-11-05 09:00:00');

-- -----------------------------------------------------------
-- MEDICAL_RECORD_DETAIL
-- RECORD_IDs 1-18 match the records above
-- ------------------------------------------------------------
INSERT INTO MEDICAL_RECORD_DETAIL (TYPE, RECORD_ID, CONTENT) VALUES

-- Record 1: Rizwan Ali - Initial Hypertension Assessment
('Consultation', 1, 'Patient presented with persistent headaches and elevated blood pressure readings at home. BP measured at 150/95 mmHg. Patient reports no prior diagnosis. Family history of hypertension noted. Prescribed Lisinopril 10mg once daily and advised low-sodium diet.'),
('Lab',          1, 'CBC: Normal. Serum Creatinine: 0.9 mg/dL (normal). Lipid Panel: Total Cholesterol 210 mg/dL, LDL 135 mg/dL (borderline high). Fasting Glucose: 95 mg/dL. Urinalysis: No proteinuria detected.'),

-- Record 2: Rizwan Ali - Follow-Up
('Consultation', 2, 'Follow-up visit after 3 months on Lisinopril 10mg. BP now controlled at 128/82 mmHg. Patient reports good medication adherence and has reduced salt intake. No side effects reported. Continue current medication. Repeat lipid panel recommended in 6 months.'),
('Lab',          2, 'Lipid Panel: Total Cholesterol 188 mg/dL, LDL 110 mg/dL (improved). Serum Potassium: 4.1 mEq/L (normal). Renal function unchanged.'),

-- Record 3: Hina Javed - Diabetes Diagnosis
('Consultation', 3, 'Patient presented with complaints of increased thirst, frequent urination, and fatigue for 2 months. Fasting glucose confirmed at 178 mg/dL consistent with Type 2 Diabetes Mellitus. Started on Metformin 500mg twice daily with meals. Dietary counseling provided. Referred to nutritionist.'),
('Lab',          3, 'Fasting Blood Glucose: 178 mg/dL (high). HbA1c: 8.2% (poorly controlled). Urine Microalbumin: Negative. Serum Creatinine: 0.8 mg/dL. Thyroid function: Normal.'),

-- Record 4: Hina Javed - Quarterly Review
('Consultation', 4, 'Quarterly diabetes review. Patient reports improved energy levels and dietary compliance. HbA1c has improved significantly. Continue Metformin 500mg twice daily. Discussed importance of regular physical activity. Eye exam and foot exam completed, both normal.'),
('Lab',          4, 'HbA1c: 6.9% (improved, approaching target). Fasting Blood Glucose: 118 mg/dL. Lipid Panel: Within normal limits. eGFR: 88 mL/min (normal). Blood pressure: 122/78 mmHg.'),

-- Record 5: Omar Farhan - General Checkup
('Consultation', 5, 'Routine general health checkup. Patient is 29 years old, no chronic illnesses reported. BMI 25.3, within normal range. Vitals stable. No abnormalities detected on physical examination. Advised to maintain current lifestyle and return annually.'),
('Lab',          5, 'CBC: All values within normal range. Liver Function Tests: Normal. Serum Glucose: 88 mg/dL. Lipid Panel: Total Cholesterol 172 mg/dL (normal). Urinalysis: Clear.'),

-- Record 6: Omar Farhan - Fever Visit
('Consultation', 6, 'Patient presented with 3-day history of fever (38.8°C), sore throat, and mild body aches. Throat examination showed erythema and tonsillar exudate. Rapid strep test positive. Prescribed Amoxicillin 500mg three times daily for 10 days and Paracetamol 500mg for fever management.'),
('Lab',          6, 'Rapid Streptococcal Antigen Test: Positive. WBC: 11,200/µL (mildly elevated, consistent with bacterial infection). CRP: 18 mg/L (elevated).'),

-- Record 7: Laila Naseer - Asthma Evaluation
('Consultation', 7, 'Patient presented with recurrent episodes of wheezing, shortness of breath, and nighttime cough for 6 months. Triggered by dust and cold air. Diagnosed with mild persistent asthma. Prescribed Salbutamol inhaler as reliever and advised to avoid known triggers. Spirometry ordered.'),
('Lab',          7, 'Spirometry: FEV1/FVC ratio 0.71 (mildly reduced), FEV1 78% predicted, consistent with obstructive pattern. Post-bronchodilator FEV1 improved to 91% predicted confirming reversible airway obstruction. Peak Flow: 380 L/min.'),
('Radiology',    7, 'Chest X-Ray (PA view): Lungs appear hyperinflated bilaterally. No consolidation, pleural effusion, or pneumothorax identified. Cardiac silhouette normal in size. Impression: Changes consistent with asthma; no acute cardiopulmonary pathology.'),

-- Record 8: Laila Naseer - Exacerbation Follow-Up
('Consultation', 8, 'Patient visited following a moderate asthma exacerbation triggered by viral upper respiratory infection. Required 3 days of increased Salbutamol use. Current peak flow 340 L/min (below personal best). Short course of oral Prednisolone 5mg prescribed for 5 days. Reviewed inhaler technique.'),
('Lab',          8, 'Sputum Culture: No pathogenic organisms isolated. Eosinophil count: 450/µL (mildly elevated). IgE level: 180 IU/mL (elevated, suggesting atopic component).'),

-- Record 9: Shahid Awan - Pre-Employment Exam
('Consultation', 9, 'Pre-employment medical examination for corporate position. Patient is 24 years old and in apparent good health. No medical history of note. Full physical examination performed. Vision 6/6 bilaterally. Hearing normal. Cleared for employment with no restrictions.'),
('Lab',          9, 'CBC: Normal. Blood Glucose (Random): 92 mg/dL. Hepatitis B Surface Antigen: Negative. Hepatitis C Antibody: Negative. Urinalysis: Normal. ECG: Normal sinus rhythm.'),

-- Record 10: Shahid Awan - Sports Injury
('Consultation', 10, 'Patient presented after twisting right ankle during football. Swelling and tenderness over lateral malleolus. Ottawa Ankle Rules applied - X-ray indicated. No bony tenderness over base of 5th metatarsal. Diagnosed with Grade II lateral ankle sprain. RICE protocol advised. Ibuprofen 400mg prescribed for pain and inflammation.'),
('Radiology',    10, 'Right Ankle X-Ray (AP & Lateral views): No fracture or dislocation identified. Soft tissue swelling noted laterally. Mortise joint intact. Impression: No acute osseous pathology; findings consistent with ligamentous sprain.'),

-- Record 11: Noor Butt - Migraine Diagnosis
('Consultation', 11, 'Patient presented with recurrent unilateral throbbing headaches, nausea, and photophobia occurring 3-4 times per month for the past year. Duration 6-12 hours. Neurological examination normal. Diagnosis of migraine without aura established. Prescribed Sumatriptan 50mg for acute attacks. Trigger diary advised.'),
('Lab',          11, 'CBC and metabolic panel: Within normal limits. Thyroid function: Normal TSH 2.1 mIU/L. ESR: 12 mm/hr (normal). Imaging deferred pending response to treatment.'),

-- Record 12: Noor Butt - Neurological Follow-Up
('Consultation', 12, 'Follow-up for migraine management. Patient reports Sumatriptan effective for aborting attacks. Frequency reduced to 1-2 episodes per month with trigger avoidance (caffeine, irregular sleep). No adverse effects from medication. Continue current management. Prophylactic therapy not yet required.'),
('Radiology',    12, 'MRI Brain (with and without contrast): No intracranial mass lesion, hemorrhage, or infarction identified. Ventricles and sulci normal for age. No abnormal enhancement. Impression: Normal MRI brain.'),

-- Record 13: Waqas Chaudhry - Obesity Consultation
('Consultation', 13, 'Patient presented for obesity management. BMI calculated at 33.4 kg/m2 (Obesity Class I). Blood pressure 138/88 mmHg. No current medications. Comprehensive metabolic screening ordered. Counseled on lifestyle modification, caloric deficit diet, and importance of regular aerobic exercise. Referred to dietitian.'),
('Lab',          13, 'Fasting Blood Glucose: 108 mg/dL (impaired fasting glucose - pre-diabetic range). HbA1c: 6.1% (pre-diabetic). Lipid Panel: Total Cholesterol 225 mg/dL, Triglycerides 198 mg/dL (both elevated). TSH: 3.4 mIU/L (normal). Liver enzymes: ALT mildly elevated at 52 U/L suggesting possible fatty liver.'),

-- Record 14: Waqas Chaudhry - Progress Review
('Consultation', 14, 'Weight management progress review at 5 months. Patient has lost 6 kg through dietary changes and 30-minute daily walks. BMI now 31.6. BP improved to 128/82 mmHg. Patient motivated to continue. Fasting glucose trending downward. No pharmacological intervention required at this stage. Follow-up in 3 months.'),
('Lab',          14, 'Fasting Blood Glucose: 98 mg/dL (improved to normal range). HbA1c: 5.7% (improved). Lipid Panel: Total Cholesterol 198 mg/dL, Triglycerides 155 mg/dL (both improved). ALT: 38 U/L (normalizing).'),

-- Record 15: Sadia Rehman - Annual Physical
('Consultation', 15, 'Routine annual physical examination. Patient is 21 years old, no complaints. BMI 18.8, slightly underweight. Advised caloric increase and balanced diet. All systems reviewed and within normal limits. Vaccinations up to date. Pap smear deferred to next visit.'),
('Lab',          15, 'CBC: Hemoglobin 11.2 g/dL (mildly low - iron deficiency suspected). Serum Ferritin: 8 ng/mL (low). Iron studies confirm iron deficiency anemia. Blood Glucose: 84 mg/dL. Thyroid: Normal. Prescribed oral iron supplementation.'),

-- Record 16: Sadia Rehman - GI Complaint
('Consultation', 16, 'Patient presented with 1-week history of epigastric pain, bloating, and nausea worse after meals. No vomiting or blood in stool. H. pylori rapid test performed. Prescribed Omeprazole 20mg once daily before breakfast. Advised to avoid spicy food, NSAIDs, and carbonated drinks.'),
('Lab',          16, 'H. pylori Stool Antigen Test: Positive. CBC: Normal. Serum Amylase and Lipase: Normal, ruling out pancreatitis. LFTs: Normal. Stool routine examination: No parasites or blood detected.'),

-- Record 17: Faisal Zafar - Arthritis Assessment
('Consultation', 17, 'Patient presented with bilateral hand joint pain, morning stiffness lasting over 1 hour, and joint swelling in the metacarpophalangeal joints for 4 months. Rheumatoid factor and anti-CCP ordered. Diagnosed with early rheumatoid arthritis. Initiated Ibuprofen 400mg three times daily with meals and referred to rheumatologist.'),
('Lab',          17, 'Rheumatoid Factor (RF): 64 IU/mL (positive). Anti-CCP Antibodies: Strongly positive (>200 U/mL). ESR: 58 mm/hr (elevated). CRP: 32 mg/L (elevated). CBC: Mild normocytic anemia (Hb 11.8 g/dL). X-Ray Hands: Periarticular osteopenia bilaterally, no erosions yet.'),
('Radiology',    17, 'X-Ray Bilateral Hands (PA view): Periarticular soft tissue swelling and osteopenia involving metacarpophalangeal and proximal interphalangeal joints bilaterally. No bony erosions identified at this stage. Impression: Early inflammatory arthropathy changes consistent with rheumatoid arthritis.'),

-- Record 18: Faisal Zafar - Pain Management Follow-Up
('Consultation', 18, 'Follow-up visit for rheumatoid arthritis pain management. Patient reports partial relief with Ibuprofen but morning stiffness persisting. Rheumatologist has initiated Methotrexate. Advised to take folic acid supplementation alongside Methotrexate. Discussed long-term disease management and joint protection strategies.'),
('Lab',          18, 'ESR: 42 mm/hr (improving). CRP: 18 mg/L (improving). LFTs: Normal (monitoring due to Methotrexate). CBC: Hemoglobin stable at 11.6 g/dL. Renal function: Normal. Anti-CCP: Remains positive, consistent with disease activity.');