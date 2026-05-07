-- ============================================================
-- SEED DATA FOR HOSPITAL MANAGEMENT SYSTEM
-- ============================================================

-- ============================================================
-- DEPARTMENTS (5)
-- ============================================================
-- Disable foreign key checks to allow truncation
SET FOREIGN_KEY_CHECKS = 0;

-- Core User & Role Tables
TRUNCATE TABLE USERS;
TRUNCATE TABLE DEPARTMENT;
TRUNCATE TABLE DOCTOR;
TRUNCATE TABLE NURSE;
TRUNCATE TABLE PATIENT;
TRUNCATE TABLE STAFF;

-- Appointment & Scheduling Tables
TRUNCATE TABLE DOCTOR_SLOTS;
TRUNCATE TABLE DOCTOR_RECURRING_SCHEDULE;
TRUNCATE TABLE APPOINTMENT;

-- Medical Records & Prescriptions
TRUNCATE TABLE MEDICAL_RECORD;
TRUNCATE TABLE MEDICAL_RECORD_DETAIL;
TRUNCATE TABLE MEDICINE;
TRUNCATE TABLE PRESCRIPTION;
TRUNCATE TABLE PRESCRIPTION_DETAIL;

-- Requests, Payments & Workflow
TRUNCATE TABLE VERIFICATION_REQUEST;
TRUNCATE TABLE PAYMENT;
TRUNCATE TABLE ADMISSION_DISCHARGE_REQUEST;

-- Nursing & Bed Management
TRUNCATE TABLE BED;
TRUNCATE TABLE NURSE_PATIENT_ASSIGNMENT;

-- Re-enable foreign key checks
SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO DEPARTMENT (DEPARTMENT_NAME) VALUES
('Cardiology'),
('Neurology'),
('Orthopedics'),
('Pediatrics'),
('Emergency Medicine');

-- ============================================================
-- USERS (50 total: 5 admin, 10 doctor, 10 nurse, 20 patient, 10 staff)
-- Password hashes are in the format salt:hash from seed_output.txt
-- ============================================================
INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE, CREATED_DATE) VALUES

-- ADMINS (5)
('admin1', 'Omar',    'Farooq',   '35202-1234567-1', 'omar.farooq@hospital.pk',   '0300-1234567', 'wcVE0xGJGBIz6oVX21t2Jw==:yJavnnHTcaBHoqjBC16exWKcSxpVDzFfoXDSdBdk248=', 'Male',   'Admin', 1, '2024-01-01 08:00:00'),
('admin2', 'Ayesha',  'Malik',    '35202-2345678-2', 'ayesha.malik@hospital.pk',  '0301-2345678', 'O9VJ+myXo2BO/s9njD5jbA==:hvHDNd2NzNDZ3k/fojw2gh6ORHjyiFpQ1POfTsdUfpo=', 'Female', 'Admin', 1, '2024-01-01 08:00:00'),
('admin3', 'Bilal',   'Ahmed',    '35202-3456789-3', 'bilal.ahmed@hospital.pk',   '0302-3456789', '2V1yB0Bd34Rnsi/ysRPXPQ==:f2b0Qcb1Sjy6xaFbDnAQ5Jv/V08g+QzD8+YvVozkZmk=', 'Male',   'Admin', 1, '2024-01-01 08:00:00'),
('admin4', 'Sana',    'Khan',     '35202-4567890-4', 'sana.khan@hospital.pk',     '0303-4567890', 'KhN2PlADWEmpkivAUHEsXg==:IadbRpdT+wLXN2v1xBiL/9N8M72d/G2LjpzFPqByHYo=', 'Female', 'Admin', 1, '2024-01-01 08:00:00'),
('admin5', 'Zubair',  'Hussain',  '35202-5678901-5', 'zubair.hussain@hospital.pk','0304-5678901', 'Gz6pbAD0aqB72jubhr1VTg==:wlLZNEB0TpcdZh5FKaLOqxb06GpNp3zVw6kG7+x/nLU=', 'Male',   'Admin', 1, '2024-01-01 08:00:00'),

-- DOCTORS (10)
('doctor1',  'Imran',    'Qureshi',  '35202-6789012-1', 'imran.qureshi@hospital.pk',  '0310-6789012', 'ZL0VQIHUYzsQ/HbnstxTlw==:rojarz4VH4Ph9spx5retKi88Us/TX5pdfqoWnDr93G8=', 'Male',   'Doctor', 1, '2024-01-05 09:00:00'),
('doctor2',  'Nadia',    'Siddiqui', '35202-7890123-2', 'nadia.siddiqui@hospital.pk',  '0311-7890123', 'PZKMs1Whk/NGxzH5lDmc+w==:Ubbs2X2XNUymfjAYqQvIVtljZPmxxWggoJ9z9X+FDfg=', 'Female', 'Doctor', 1, '2024-01-05 09:00:00'),
('doctor3',  'Tariq',    'Mehmood',  '35202-8901234-3', 'tariq.mehmood@hospital.pk',   '0312-8901234', 'sCxAzVr2rotd2wO2RE0qUA==:PRmHN9GI6fLqY/bqdEQAFMja94mnaE89aX00o9VwZwU=', 'Male',   'Doctor', 1, '2024-01-05 09:00:00'),
('doctor4',  'Farah',    'Baig',     '35202-9012345-4', 'farah.baig@hospital.pk',      '0313-9012345', 'LffKl76DVy9MA79MkljffQ==:r9uvKrcKpJWGiMN/C/8igFzbnO8GFBn9E9NyXaSub7Y=', 'Female', 'Doctor', 1, '2024-01-05 09:00:00'),
('doctor5',  'Hassan',   'Rizvi',    '35202-0123456-5', 'hassan.rizvi@hospital.pk',    '0314-0123456', 'L81N0n4LjbQISNtP7nXzRQ==:GZUNMugpV2quqBmC1w24Oej26VDVUIbteOrcqF6M3L8=', 'Male',   'Doctor', 1, '2024-01-05 09:00:00'),
('doctor6',  'Mariam',   'Akhtar',   '35202-1234560-6', 'mariam.akhtar@hospital.pk',   '0315-1234560', '8uXeVJBerpPye+5CjvrUcg==:egVdKTb0dTrOro4L0TDiVLLEr188HLm1qG7Z1oRa+ZA=', 'Female', 'Doctor', 1, '2024-01-05 09:00:00'),
('doctor7',  'Kamran',   'Shah',     '35202-2345601-7', 'kamran.shah@hospital.pk',     '0316-2345601', 'SoOAwebbmN6LphWlt2D/cg==:DqKVGMckws1olFI/im09m5NsfGisuQI8Io2LNRGbfn4=', 'Male',   'Doctor', 1, '2024-01-05 09:00:00'),
('doctor8',  'Rabia',    'Chaudhry', '35202-3456012-8', 'rabia.chaudhry@hospital.pk',  '0317-3456012', 'bVgtqEdZW386d4qJ+aYtvQ==:PUzPmWUoVKMBBcoCBNLQyXhgLZ5U7K7SFxKIj1XslqI=', 'Female', 'Doctor', 1, '2024-01-05 09:00:00'),
('doctor9',  'Faisal',   'Javed',    '35202-4560123-9', 'faisal.javed@hospital.pk',    '0318-4560123', 'iBIGVFhOiTiDICPL876csA==:1ueA13urH9hpiQdsN1QHDZYg0BjeQnuxsYVK9FJYr6A=', 'Male',   'Doctor', 1, '2024-01-05 09:00:00'),
('doctor10', 'Amna',     'Butt',     '35202-5601234-0', 'amna.butt@hospital.pk',       '0319-5601234', 'iHJ9e7S1arYmln5NbXcAUA==:QlkX8O/OXTpb9hqr3p7IM0NO169k2K+pNqBhkHS0g+o=', 'Female', 'Doctor', 1, '2024-01-05 09:00:00'),

-- NURSES (10)
('nurse1',  'Hina',     'Nawaz',    '35202-6012345-1', 'hina.nawaz@hospital.pk',     '0320-6012345', 'lNfibNsJGWJ08sLhRA6CeA==:hNQOaI7h4cqDrpntAkCzSir9KH0kt48r/OlB6fc+r/0=', 'Female', 'Nurse', 1, '2024-01-10 09:00:00'),
('nurse2',  'Sajid',    'Rehman',   '35202-7012345-2', 'sajid.rehman@hospital.pk',    '0321-7012345', 'b/SmfsqVxTLuw3Bpk1eXLg==:NosEHhNPPO1Tyl3BOjs89+75AnQ7t6vd3fX/HTMhTEg=', 'Male',   'Nurse', 1, '2024-01-10 09:00:00'),
('nurse3',  'Lubna',    'Aslam',    '35202-8012345-3', 'lubna.aslam@hospital.pk',     '0322-8012345', '7qHWGWeoIuPK1M7ox/lLYQ==:iRs6RxBz0c5dLHe+UhI+ce6VXMUrE7SNYu12mD3v7B0=', 'Female', 'Nurse', 1, '2024-01-10 09:00:00'),
('nurse4',  'Usman',    'Ghani',    '35202-9012346-4', 'usman.ghani@hospital.pk',     '0323-9012346', 'u2kTuYapm0mxghkUFjC4Eg==:lwHhRim/386lXOd4jWzUYFqbI0HzGjMNpQ+PW31UF0o=', 'Male',   'Nurse', 1, '2024-01-10 09:00:00'),
('nurse5',  'Sadia',    'Parveen',  '35202-0123457-5', 'sadia.parveen@hospital.pk',   '0324-0123457', 'Aa0KsYWY9b7nXfiC6t9mFA==:K/8aUZq513Pi6sQeF3J7nYt2CqpzfjeXG5at+gd6k4Y=', 'Female', 'Nurse', 1, '2024-01-10 09:00:00'),
('nurse6',  'Arslan',   'Mirza',    '35202-1234561-6', 'arslan.mirza@hospital.pk',    '0325-1234561', 'jnMRjkhuuGiNaF6M/kcBgw==:rWBA4HMTOexNQEPW0NN0NEWz99BQLjoe+lyhmL2NmiI=', 'Male',   'Nurse', 1, '2024-01-10 09:00:00'),
('nurse7',  'Nazia',    'Islam',    '35202-2345602-7', 'nazia.islam@hospital.pk',     '0326-2345602', 'HRYaPhjRyadHEFF9kJh1ow==:Omv5gxsAKm8R0mTyFj7V+AqpFYAMivmCdg18y5Ld6v8=', 'Female', 'Nurse', 1, '2024-01-10 09:00:00'),
('nurse8',  'Waqas',    'Anwar',    '35202-3456013-8', 'waqas.anwar@hospital.pk',     '0327-3456013', 'kQB1EBk1LHpVTNfAenpjZw==:yEQK0jCGTyevhIJwqnGyY86JSKtOHWWDB6E0pWmJRRk=', 'Male',   'Nurse', 1, '2024-01-10 09:00:00'),
('nurse9',  'Zara',     'Yousaf',   '35202-4560124-9', 'zara.yousaf@hospital.pk',     '0328-4560124', 'aU9W7v0Iq9hctZE5RLpuuw==:AeoB+XQQMb7NnZYtoqLAMcDce5F7+WoInYtGIDqxCfA=', 'Female', 'Nurse', 1, '2024-01-10 09:00:00'),
('nurse10', 'Hamza',    'Saeed',    '35202-5601235-0', 'hamza.saeed@hospital.pk',     '0329-5601235', 'X8pUreZ7KMsvqcrmWfDVBg==:ZDgHdU4aAMXSu0AQ6SQqZrRxatuKgbekcrwQ+S7kvvo=', 'Male',   'Nurse', 1, '2024-01-10 09:00:00'),

-- PATIENTS (20)
('patient1',  'Ali',      'Zaman',    '35202-6123456-1', 'ali.zaman@gmail.com',        '0330-6123456', 'QmoHhFjqauu93nYJUTM3Sg==:UGPHMP5lubaLwnuar6ewAleqSt4Y7TVJV8ff56lslOI=', 'Male',   'Patient', 1, '2024-02-01 10:00:00'),
('patient2',  'Sana',     'Riaz',     '35202-7123456-2', 'sana.riaz@gmail.com',         '0331-7123456', '+rNn8yMQM70evnjm8EAFEg==:naZkjS4uTGV8V3Ce89wkB116ZxNjtIj0skxhBBvJs5Y=', 'Female', 'Patient', 1, '2024-02-02 10:00:00'),
('patient3',  'Umar',     'Shafi',    '35202-8123456-3', 'umar.shafi@gmail.com',        '0332-8123456', '67DAy+DPRJ3qTBUPhW0EFw==:dJ1lQAaPR0w6PH3n4uaOlRwOdsgKAiUDCZZunDoxX2Q=', 'Male',   'Patient', 1, '2024-02-03 10:00:00'),
('patient4',  'Rida',     'Noor',     '35202-9123456-4', 'rida.noor@gmail.com',         '0333-9123456', 'Xe3a2TZb24TPTC/4+9YtFQ==:WxI8FWAEAUmLPRpVFSyIsIIuBKPJpTm5/goFVZpTvLY=', 'Female', 'Patient', 1, '2024-02-04 10:00:00'),
('patient5',  'Kashif',   'Latif',    '35202-0234567-5', 'kashif.latif@gmail.com',      '0334-0234567', 'Js0koJ1NVPHOOfM+FTbN5A==:cSdloCyB3l30aql1bZIpdngTBJke/8FI9pyDIHfqtZ4=', 'Male',   'Patient', 1, '2024-02-05 10:00:00'),
('patient6',  'Mahnoor',  'Ijaz',     '35202-1234562-6', 'mahnoor.ijaz@gmail.com',      '0335-1234562', 'YmoRhm0AxzN4ANBD3JKO3A==:iTenizM/bSTgvxW2Mb1+Fk241moOeWjFcDueMuWJxBI=', 'Female', 'Patient', 1, '2024-02-06 10:00:00'),
('patient7',  'Jawad',    'Rana',     '35202-2345603-7', 'jawad.rana@gmail.com',        '0336-2345603', 'joMOxB88efEWAV4VAWPvEw==:gJD/5pwu0xmuk8pgZljNHhKB/QJmHdVFExG98i6jm0I=', 'Male',   'Patient', 1, '2024-02-07 10:00:00'),
('patient8',  'Irum',     'Shahid',   '35202-3456014-8', 'irum.shahid@gmail.com',       '0337-3456014', 'KpyKd4XmNes33H7rZxvsTw==:DltvUUoCA4QO0xomgOG4MRJHaX+mfaVSrLsl4k143ec=', 'Female', 'Patient', 1, '2024-02-08 10:00:00'),
('patient9',  'Shoaib',   'Dar',      '35202-4560125-9', 'shoaib.dar@gmail.com',        '0338-4560125', '8rkWmB4Z4AMlT1DdJ4wfTg==:GoyfHGgJeGF9nINwxod+eCb7PD3Sx754M9C2TzpwkIU=', 'Male',   'Patient', 1, '2024-02-09 10:00:00'),
('patient10', 'Amina',    'Waqar',    '35202-5601236-0', 'amina.waqar@gmail.com',       '0339-5601236', 'kjHQRo09U8mFTCgJH/9ROA==:lVWIK/zXdjQuFVqQqg9SFhnJtHzhQhM8IqzWyBl0KoQ=', 'Female', 'Patient', 1, '2024-02-10 10:00:00'),
('patient11', 'Nabeel',   'Ashraf',   '35202-6234567-1', 'nabeel.ashraf@gmail.com',     '0340-6234567', 'vamuHnFp/+g4BtQxPJ4JHw==:/o1wb3HsAtFQhcnks8pNw+Y8KXCfkuYDkQ0/KMwH/Dk=', 'Male',   'Patient', 1, '2024-02-11 10:00:00'),
('patient12', 'Kiran',    'Pervaiz',  '35202-7234567-2', 'kiran.pervaiz@gmail.com',     '0341-7234567', '30aNXllVb0z+mWOKYkfNBA==:ly1kSdTwV/H3dORwgJLaRv/0vfRREzYUzjJXismhr2g=', 'Female', 'Patient', 1, '2024-02-12 10:00:00'),
('patient13', 'Tahir',    'Gul',      '35202-8234567-3', 'tahir.gul@gmail.com',         '0342-8234567', 'bvWsg4PoxS6W5iJ1/piHLA==:Yuv+FKuqLSpwgaKrfHYxCIGYnuDNkeqvdG+VnhSRqOo=', 'Male',   'Patient', 1, '2024-02-13 10:00:00'),
('patient14', 'Yasmin',   'Toor',     '35202-9234567-4', 'yasmin.toor@gmail.com',       '0343-9234567', 'Y6FNnv1uI82/1M+i84o8FQ==:PrqquQHQibKJqkVVtTF8vmeiZqWn5FEAbrV4NlkTm6g=', 'Female', 'Patient', 1, '2024-02-14 10:00:00'),
('patient15', 'Adeel',    'Mughal',   '35202-0345678-5', 'adeel.mughal@gmail.com',      '0344-0345678', 'cwKmf7+jJQ3WEbl7xKvTHQ==:DZmIAt8iAAkCRmNJTeRKguBw4umv34FGyX3mw9P/hwM=', 'Male',   'Patient', 1, '2024-02-15 10:00:00'),
('patient16', 'Saira',    'Abbasi',   '35202-1345678-6', 'saira.abbasi@gmail.com',      '0345-1345678', 'UEil6y/TsEQxkRN21GnuyQ==:4CUyW1y0RMTPoHJm8j23DoeDQkPWDmnU5DRFkA6Jbjw=', 'Female', 'Patient', 1, '2024-02-16 10:00:00'),
('patient17', 'Rahim',    'Bhatti',   '35202-2345604-7', 'rahim.bhatti@gmail.com',      '0346-2345604', 'v39UZY9J79utBCie84UHwA==:trZv1/VuoGmCcWeutwb6MVXPLO5hWTD+H1dHEyyBKnM=', 'Male',   'Patient', 1, '2024-02-17 10:00:00'),
('patient18', 'Noor',     'Fatima',   '35202-3456015-8', 'noor.fatima@gmail.com',       '0347-3456015', 'UeFwW6ysgL/+C4V0bOKlIQ==:X2od2XYV/oCVbT9UDdfxBzQrSUWBv5/bffGqyqgnZ5Q=', 'Female', 'Patient', 1, '2024-02-18 10:00:00'),
('patient19', 'Zain',     'Haider',   '35202-4560126-9', 'zain.haider@gmail.com',       '0348-4560126', 'un51bsOO4DyrSFb7LsHO6w==:99Y3hDXamsfi+WUwXkr8h0UzpzMmpy7RqxHZWMWHLuY=', 'Male',   'Patient', 1, '2024-02-19 10:00:00'),
('patient20', 'Maria',    'Sultan',   '35202-5601237-0', 'maria.sultan@gmail.com',      '0349-5601237', 'ZNHsO52lNZA4qnCQnrjqqA==:ViID01K6puiSSOJxTSBQ7eY1UdxPKCtYiw0vAqR7nAY=', 'Female', 'Patient', 1, '2024-02-20 10:00:00'),

-- STAFF (10)
('staff1',  'Pervez',   'Iqbal',    '35202-6345678-1', 'pervez.iqbal@hospital.pk',   '0350-6345678', 'orL46OGxNqMo6nYhbL+Y8w==:mE9BXFhSEs4bFYSu7RBbvjV0+UFyuiCg8S9lkHImN7g=', 'Male',   'Staff', 1, '2024-01-15 08:00:00'),
('staff2',  'Shazia',   'Farhat',   '35202-7345678-2', 'shazia.farhat@hospital.pk',   '0351-7345678', 'E1oIR1lC1xoj56Ah86UEPA==:LrMERZFSmGfODru8bOA0mhPVmNnTpiUKz0PkElSg/bc=', 'Female', 'Staff', 1, '2024-01-15 08:00:00'),
('staff3',  'Rizwan',   'Khalid',   '35202-8345678-3', 'rizwan.khalid@hospital.pk',   '0352-8345678', 'QYoFpHMwH4S139bRdwN4kQ==:mwNKWqZmjhFhowVIjT17IRtiyHS1DmohWnowJ7CNlFs=', 'Male',   'Staff', 1, '2024-01-15 08:00:00'),
('staff4',  'Faiza',    'Waheed',   '35202-9345678-4', 'faiza.waheed@hospital.pk',    '0353-9345678', 'vC/1P954TayxRDNCsYZSlA==:psAsp4ZdMYGLLCzTSScB7Xq5t95ID/hvLO9rbehi34c=', 'Female', 'Staff', 1, '2024-01-15 08:00:00'),
('staff5',  'Salman',   'Channa',   '35202-0456789-5', 'salman.channa@hospital.pk',   '0354-0456789', 'miOwwEMv+0upcQdpf84hOg==:NfODrgnBJXYZYgvIdT8vimZXND6UUNEwXuibjQCbaQs=', 'Male',   'Staff', 1, '2024-01-15 08:00:00'),
('staff6',  'Bushra',   'Naeem',    '35202-1456789-6', 'bushra.naeem@hospital.pk',    '0355-1456789', '3/tjvEP8SLMrE/JlWkLECA==:IeLSVRqzg1gE5zh9F+KOFhhmH5guXQvi0YuzeqYBQ68=', 'Female', 'Staff', 1, '2024-01-15 08:00:00'),
('staff7',  'Junaid',   'Tanvir',   '35202-2456789-7', 'junaid.tanvir@hospital.pk',   '0356-2456789', 'tcNWhDbx2vh/X1GjVLnvhw==:KRcyOtiFrptYGMGAQ8zsEv/HV2jMX0vPVWUiu6tDBfY=', 'Male',   'Staff', 1, '2024-01-15 08:00:00'),
('staff8',  'Samia',    'Zafar',    '35202-3456016-8', 'samia.zafar@hospital.pk',     '0357-3456016', 'd+21Xtw3fUvCYigA8VV2VQ==:NgXUg239oYMHlPNGK0rzJdhZeslJscdCZiBfuzZyUYM=', 'Female', 'Staff', 1, '2024-01-15 08:00:00'),
('staff9',  'Asad',     'Memon',    '35202-4560127-9', 'asad.memon@hospital.pk',      '0358-4560127', 'MiCTjVTxy4GD76cY878izA==:2CIBc64H4UwjXducazjTqCnOWOt9Rg9gO+AKcUJnwb8=', 'Male',   'Staff', 1, '2024-01-15 08:00:00'),
('staff10', 'Nabeela',  'Rashid',   '35202-5601238-0', 'nabeela.rashid@hospital.pk',  '0359-5601238', 'ciTSn108bu8ThzKjbKTvcw==:uyFKB0A3np4wCWtl3/RKC9iYUlusrOS/NxohO5X/XnQ=', 'Female', 'Staff', 1, '2024-01-15 08:00:00');

-- ============================================================
-- DOCTOR table
-- USER_IDs for doctors: 6–15 (doctor1=6 ... doctor10=15)
-- DEPARTMENT_IDs: 1=Cardiology,2=Neurology,3=Orthopedics,4=Pediatrics,5=Emergency
-- ============================================================
INSERT INTO DOCTOR (USER_ID, DEPARTMENT_ID, SPECIALIZATION, ABOUT_ME, QUALIFICATION, RATING, CONSULTATION_FEE) VALUES
(6,  1, 'Interventional Cardiology',  'Over 15 years experience treating complex cardiac conditions.',          'MBBS, FCPS (Cardiology)',              4.80, 2000.00),
(7,  2, 'Neurosurgery',               'Specialized in minimally invasive brain and spine surgeries.',           'MBBS, FCPS (Neurosurgery)',             4.75, 2500.00),
(8,  3, 'Joint Replacement Surgery',  'Expert in knee and hip replacement with 12 years of practice.',         'MBBS, FCPS (Orthopedic Surgery)',       4.60, 1800.00),
(9,  4, 'Neonatology',                'Dedicated to the care of newborns and premature infants.',               'MBBS, FCPS (Pediatrics), Fellowship',  4.90, 1500.00),
(10, 5, 'Emergency Medicine',         'Experienced EM physician managing critical trauma and acute cases.',     'MBBS, FCPS (Emergency Medicine)',      4.70, 1200.00),
(11, 1, 'Electrophysiology',          'Focus on arrhythmia management and cardiac rhythm disorders.',           'MBBS, MD (Cardiology)',                 4.55, 2200.00),
(12, 2, 'Clinical Neurology',         'Expertise in stroke, epilepsy, and movement disorders.',                 'MBBS, FCPS (Neurology)',                4.65, 2000.00),
(13, 3, 'Sports Medicine',            'Treating sports injuries and musculoskeletal conditions.',                'MBBS, Diploma Sports Medicine',        4.50, 1600.00),
(14, 4, 'Pediatric Cardiology',       'Managing congenital and acquired heart diseases in children.',           'MBBS, FCPS (Pediatric Cardiology)',    4.85, 2300.00),
(15, 5, 'Trauma Surgery',             'Handling multi-trauma patients and surgical emergencies 24/7.',          'MBBS, FCPS (General Surgery)',         4.40, 1400.00);

-- ============================================================
-- NURSE table
-- USER_IDs for nurses: 16–25 (nurse1=16 ... nurse10=25)
-- ============================================================
INSERT INTO NURSE (USER_ID, DEPARTMENT_ID, SHIFT) VALUES
(16, 4, 'Morning'),
(17, 5, 'Evening'),
(18, 1, 'Night'),
(19, 2, 'Morning'),
(20, 3, 'Evening'),
(21, 4, 'Night'),
(22, 5, 'Morning'),
(23, 1, 'Evening'),
(24, 2, 'Night'),
(25, 3, 'Morning');

-- ============================================================
-- PATIENT table
-- USER_IDs for patients: 26–45 (patient1=26 ... patient20=45)
-- ============================================================
INSERT INTO PATIENT (USER_ID, DOB, BLOOD_GROUP, ADDRESS, CITY, EMERGENCY_NAME, EMERGENCY_PHONE, HEIGHT_CM, WEIGHT_KG, ALLERGIES, DISEASES, MEDICATIONS) VALUES
(26, '1990-03-15', 'A+',  'House 12 Street 4 F-8',       'Islamabad',  'Zaman Ali',      '0300-9876543', 175.00, 72.00, 'Penicillin',          'Hypertension',              'Amlodipine 5mg'),
(27, '1995-07-22', 'B+',  'Flat 3 Block D Gulberg',      'Lahore',     'Riaz Ahmed',     '0301-8765432', 162.00, 58.00, NULL,                  'Asthma',                    'Salbutamol inhaler'),
(28, '1988-11-01', 'O-',  'House 45 Saddar',             'Rawalpindi', 'Shafi Umar Sr.', '0302-7654321', 180.00, 85.00, 'Sulfa drugs',         'Diabetes Type 2',           'Metformin 500mg'),
(29, '2000-01-30', 'AB+', 'Apartment 7 DHA Phase 2',     'Karachi',    'Noor Bano',      '0303-6543210', 158.00, 52.00, NULL,                  NULL,                        NULL),
(30, '1982-05-18', 'A-',  'House 9 Johar Town',          'Lahore',     'Latif Bashir',   '0304-5432109', 172.00, 90.00, 'NSAIDs',              'Coronary Artery Disease',   'Aspirin 75mg, Atorvastatin'),
(31, '1998-09-10', 'B-',  'House 22 Hayatabad Ph3',      'Peshawar',   'Ijaz Hussain',   '0305-4321098', 165.00, 63.00, NULL,                  'Migraine',                  'Sumatriptan'),
(32, '1975-12-25', 'O+',  'House 55 Model Town',         'Lahore',     'Rana Tariq',     '0306-3210987', 178.00, 95.00, 'Latex',               'Hypertension, Gout',        'Losartan 50mg, Allopurinol'),
(33, '2005-04-03', 'A+',  'Plot 8 Sector G-10',          'Islamabad',  'Shahid Ameen',   '0307-2109876', 155.00, 48.00, 'Shellfish',           NULL,                        NULL),
(34, '1993-08-19', 'AB-', 'House 33 Clifton Block 2',    'Karachi',    'Dar Rasheed',    '0308-1098765', 182.00, 80.00, NULL,                  'Hypothyroidism',            'Levothyroxine 50mcg'),
(35, '1987-02-14', 'B+',  'House 6 University Road',     'Peshawar',   'Waqar Zaman',    '0309-0987654', 160.00, 65.00, 'Aspirin',             'GERD',                      'Omeprazole 20mg'),
(36, '1970-06-30', 'O+',  'House 100 Satellite Town',    'Rawalpindi', 'Ashraf Nisar',   '0310-9876540', 168.00, 88.00, NULL,                  'COPD, Hypertension',        'Tiotropium, Amlodipine'),
(37, '2003-10-05', 'A-',  'Flat 14 Bahria Phase 4',      'Rawalpindi', 'Pervaiz Kiran',  '0311-8765431', 156.00, 50.00, 'Pollen',              'Allergic Rhinitis',         'Cetirizine'),
(38, '1965-01-20', 'B+',  'House 77 Peoples Colony',     'Faisalabad', 'Gul Nabi',       '0312-7654320', 170.00, 78.00, NULL,                  'Diabetes Type 2, Arthritis','Metformin 1000mg, Ibuprofen'),
(39, '1992-11-11', 'O-',  'House 18 Defence Ph 1',       'Lahore',     'Toor Rashid',    '0313-6543201', 164.00, 60.00, 'Dairy',               'Irritable Bowel Syndrome',  'Mebeverine'),
(40, '1985-07-07', 'AB+', 'House 3 Askari 10',           'Lahore',     'Mughal Yasir',   '0314-5432100', 176.00, 82.00, 'Peanuts',             'Epilepsy',                  'Carbamazepine 200mg'),
(41, '2001-03-28', 'A+',  'House 24 Gulshan Iqbal',      'Karachi',    'Abbasi Javed',   '0315-4321099', 159.00, 55.00, NULL,                  'Anxiety Disorder',          'Sertraline 50mg'),
(42, '1978-09-09', 'B-',  'House 67 Iqbal Town',         'Lahore',     'Bhatti Noor',    '0316-3210988', 173.00, 92.00, 'Iodine',              'Chronic Kidney Disease',    'Erythropoietin'),
(43, '1999-05-16', 'O+',  'Flat 9 Civic Centre',         'Islamabad',  'Fatima Bibi',    '0317-2109877', 161.00, 54.00, NULL,                  NULL,                        NULL),
(44, '1991-12-31', 'A-',  'House 88 Cantt Area',         '  Rawalpindi','Haider Abbas',  '0318-1098766', 179.00, 77.00, 'Codeine',             'Asthma, Sinusitis',         'Budesonide inhaler'),
(45, '1996-08-08', 'AB-', 'House 5 Defence Ph 6',        'Karachi',    'Sultan Raza',    '0319-0987655', 166.00, 69.00, NULL,                  'Polycystic Ovary Syndrome', 'Metformin 500mg, OCP');

-- ============================================================
-- MEDICAL RECORD (2 per patient, 40 total)
-- ============================================================
INSERT INTO MEDICAL_RECORD (PATIENT_ID, TITLE, CREATED_AT) VALUES
(1,  'Initial Hypertension Assessment',            '2024-03-01 09:00:00'),
(1,  'Follow-up Blood Pressure Review',            '2024-06-15 09:30:00'),
(2,  'Asthma Diagnosis & Spirometry',              '2024-03-05 10:00:00'),
(2,  'Asthma Follow-up & Inhaler Technique Check', '2024-07-20 10:30:00'),
(3,  'Diabetes Management Plan',                   '2024-03-10 11:00:00'),
(3,  'HbA1c Review – Q2',                          '2024-06-10 11:00:00'),
(4,  'Annual Health Checkup',                      '2024-03-12 09:00:00'),
(4,  'Routine Blood Panel Results',                '2024-07-12 09:00:00'),
(5,  'Cardiac Stress Test',                        '2024-03-15 08:00:00'),
(5,  'Post-Angioplasty Follow-up',                 '2024-06-20 08:30:00'),
(6,  'Migraine Pattern Evaluation',                '2024-03-18 14:00:00'),
(6,  'Neurology Consultation Note',                '2024-07-18 14:00:00'),
(7,  'Hypertension & Gout Workup',                 '2024-03-20 10:00:00'),
(7,  'Uric Acid Level Review',                     '2024-06-25 10:00:00'),
(8,  'General Paediatric Consultation',            '2024-03-22 09:00:00'),
(8,  'Vaccination Schedule Update',                '2024-07-22 09:00:00'),
(9,  'Thyroid Function Tests',                     '2024-03-25 11:00:00'),
(9,  'Hypothyroidism Medication Adjustment',       '2024-07-25 11:30:00'),
(10, 'GERD Diagnostic Endoscopy',                  '2024-03-28 12:00:00'),
(10, 'Dietary Counselling Session',                '2024-07-28 12:00:00'),
(11, 'COPD Pulmonary Function Test',               '2024-04-01 09:00:00'),
(11, 'Oxygen Therapy Assessment',                  '2024-07-01 09:30:00'),
(12, 'ENT Allergy Panel',                          '2024-04-03 10:00:00'),
(12, 'Immunotherapy Plan',                         '2024-07-03 10:30:00'),
(13, 'Diabetic Foot Examination',                  '2024-04-05 11:00:00'),
(13, 'Arthritis Joint X-Ray Review',               '2024-07-05 11:30:00'),
(14, 'IBS Gastroenterology Consult',               '2024-04-08 13:00:00'),
(14, 'Dietary Fibre & Stress Management Plan',     '2024-07-08 13:30:00'),
(15, 'EEG for Seizure Assessment',                 '2024-04-10 08:00:00'),
(15, 'Anti-Epileptic Drug Level Review',           '2024-07-10 08:30:00'),
(16, 'Psychiatry Initial Assessment',              '2024-04-12 15:00:00'),
(16, 'Anxiety CBT Progress Note',                  '2024-07-12 15:30:00'),
(17, 'Renal Function Tests',                       '2024-04-15 09:00:00'),
(17, 'Nephrology Follow-up',                       '2024-07-15 09:30:00'),
(18, 'Pre-Employment Health Screening',            '2024-04-18 10:00:00'),
(18, 'Routine ECG',                                '2024-07-18 10:00:00'),
(19, 'Respiratory Allergy Investigation',          '2024-04-20 11:00:00'),
(19, 'Chest X-Ray & Pulmonary Consult',            '2024-07-20 11:30:00'),
(20, 'PCOS Endocrinology Assessment',              '2024-04-22 14:00:00'),
(20, 'PCOS Hormone Panel Review',                  '2024-07-22 14:30:00');

-- ============================================================
-- STAFF table
-- USER_IDs for staff: 46–55 (staff1=46 ... staff10=55)
-- ============================================================
INSERT INTO STAFF (USER_ID, DEPARTMENT_ID, SHIFT) VALUES
(46, 5, 'Morning'),
(47, 1, 'Evening'),
(48, 2, 'Night'),
(49, 3, 'Morning'),
(50, 4, 'Evening'),
(51, 5, 'Night'),
(52, 1, 'Morning'),
(53, 2, 'Evening'),
(54, 3, 'Night'),
(55, 4, 'Morning');

-- ============================================================
-- MEDICINE (20 entries, varying units/potency)
-- ============================================================
INSERT INTO MEDICINE (NAME, BRAND_NAME, UNIT, POTENCY, STOCK_QUANTITY) VALUES
('Paracetamol',      'Panadol',       'tablet',   '500mg',   500),
('Paracetamol',      'Calpol',        'syrup',    '120mg/5ml',150),
('Amoxicillin',      'Amoxil',        'capsule',  '500mg',   300),
('Ibuprofen',        'Brufen',        'tablet',   '400mg',   400),
('Metformin',        'Glucophage',    'tablet',   '500mg',   600),
('Metformin',        'Glucophage XR', 'tablet',   '1000mg',  350),
('Amlodipine',       'Norvasc',       'tablet',   '5mg',     250),
('Losartan',         'Cozaar',        'tablet',   '50mg',    200),
('Atorvastatin',     'Lipitor',       'tablet',   '20mg',    300),
('Omeprazole',       'Risek',         'capsule',  '20mg',    400),
('Salbutamol',       'Ventolin',      'injection','5mg/ml',  100),
('Cetirizine',       'Zyrtec',        'tablet',   '10mg',    350),
('Levothyroxine',    'Eltroxin',      'tablet',   '50mcg',   200),
('Carbamazepine',    'Tegretol',      'tablet',   '200mg',   150),
('Sertraline',       'Lustral',       'tablet',   '50mg',    180),
('Budesonide',       'Pulmicort',     'drops',    '0.5mg/ml',80),
('Mebeverine',       'Colofac',       'tablet',   '135mg',   200),
('Allopurinol',      'Zyloric',       'tablet',   '100mg',   250),
('Insulin Glargine', 'Lantus',        'injection','100IU/ml',120),
('Folic Acid',       'Folifer',       'tablet',   '5mg',     500);

-- ============================================================
-- BED (20 entries across different ward locations)
-- ============================================================
INSERT INTO BED (LOCATION, STATUS) VALUES
('Cardiology Ward – Room 101', 'Available'),
('Cardiology Ward – Room 102', 'Occupied'),
('Cardiology Ward – Room 103', 'Occupied'),
('Cardiology Ward – Room 104', 'Available'),
('Neurology Ward – Room 201',  'Occupied'),
('Neurology Ward – Room 202',  'Available'),
('Neurology Ward – Room 203',  'Maintenance'),
('Neurology Ward – Room 204',  'Available'),
('Orthopedics Ward – Room 301','Occupied'),
('Orthopedics Ward – Room 302','Available'),
('Orthopedics Ward – Room 303','Occupied'),
('Orthopedics Ward – Room 304','Available'),
('Pediatrics Ward – Room 401', 'Available'),
('Pediatrics Ward – Room 402', 'Occupied'),
('Pediatrics Ward – Room 403', 'Available'),
('Pediatrics Ward – Room 404', 'Maintenance'),
('Emergency Ward – Room 501',  'Occupied'),
('Emergency Ward – Room 502',  'Occupied'),
('Emergency Ward – Room 503',  'Available'),
('Emergency Ward – Room 504',  'Available');