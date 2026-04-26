CREATE TABLE USERS (
                       USER_ID INT AUTO_INCREMENT PRIMARY KEY,
                       FIRST_NAME VARCHAR(50) NOT NULL,
                       LAST_NAME VARCHAR(50) NOT NULL,
                       CNIC CHAR(15) NOT NULL UNIQUE
                           CHECK (CNIC REGEXP '^[0-9]{5}-[0-9]{7}-[0-9]{1}$'),
                       EMAIL_ADDRESS VARCHAR(100) NOT NULL UNIQUE,
                       PHONE_NUMBER VARCHAR(15) NOT NULL
                           CHECK (PHONE_NUMBER REGEXP '^[0-9\\+\\-]{7,15}$'),
                       PASSWORD_HASH VARCHAR(255) NOT NULL,
                       GENDER ENUM('Male','Female','Other') NOT NULL,
                       ROLE ENUM('Admin','Doctor','Nurse','Patient','Staff') NOT NULL,
                       IS_ACTIVE TINYINT(1) NOT NULL DEFAULT 1,
                       CREATED_DATE DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

ALTER TABLE USERS
    ADD COLUMN USERNAME VARCHAR(50) NOT NULL UNIQUE AFTER USER_ID;

INSERT INTO USERS
(USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE)
VALUES
    ('testuser', 'Asad', 'Kamil', '12345-1234567-1', 'asad@example.com', '+923001234567', '12345', 'Male', 'Patient', 1);

SELECT * FROM USERS WHERE USERNAME = 'testuser';

CREATE TABLE DEPARTMENT (
                            DEPARTMENT_ID INT AUTO_INCREMENT PRIMARY KEY,
                            DEPARTMENT_NAME VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE DOCTOR (
                        DOCTOR_ID INT AUTO_INCREMENT PRIMARY KEY,
                        USER_ID INT NOT NULL UNIQUE,
                        DEPARTMENT_ID INT NOT NULL,
                        SPECIALIZATION VARCHAR(100) NOT NULL,
                        ABOUT_ME TEXT,
                        QUALIFICATION VARCHAR(200) NOT NULL,
                        RATING DECIMAL(3,2) DEFAULT 0.00
                            CHECK (RATING BETWEEN 0.00 AND 5.00),
                        CONSULTATION_FEE DECIMAL(10,2) NOT NULL
                            CHECK (CONSULTATION_FEE >= 0),
                        CONSTRAINT FK_DOCTOR_USER FOREIGN KEY (USER_ID)
                            REFERENCES USERS(USER_ID) ON DELETE CASCADE,
                        CONSTRAINT FK_DOCTOR_DEPT FOREIGN KEY (DEPARTMENT_ID)
                            REFERENCES DEPARTMENT(DEPARTMENT_ID)
);

CREATE TABLE NURSE (
                       NURSE_ID INT AUTO_INCREMENT PRIMARY KEY,
                       USER_ID INT NOT NULL UNIQUE,
                       DEPARTMENT_ID INT NOT NULL,
                       SHIFT ENUM('Morning','Evening','Night') NOT NULL,
                       CONSTRAINT FK_NURSE_USER FOREIGN KEY (USER_ID)
                           REFERENCES USERS(USER_ID) ON DELETE CASCADE,
                       CONSTRAINT FK_NURSE_DEPT FOREIGN KEY (DEPARTMENT_ID)
                           REFERENCES DEPARTMENT(DEPARTMENT_ID)
);

CREATE TABLE PATIENT (
                         PATIENT_ID INT AUTO_INCREMENT PRIMARY KEY,
                         USER_ID INT NOT NULL UNIQUE,
                         DOB DATE NOT NULL,
                         BLOOD_GROUP ENUM('A+','A-','B+','B-','AB+','AB-','O+','O-'),
                         ADDRESS VARCHAR(255),
                         CITY VARCHAR(100),
                         EMERGENCY_NAME VARCHAR(100) NOT NULL,
                         EMERGENCY_PHONE VARCHAR(15) NOT NULL
                             CHECK (EMERGENCY_PHONE REGEXP '^[0-9\\+\\-]{7,15}$'),
                         HEIGHT_CM DECIMAL(5,2) CHECK (HEIGHT_CM > 0),
                         WEIGHT_KG DECIMAL(5,2) CHECK (WEIGHT_KG > 0),
                         ALLERGIES TEXT,
                         DISEASES TEXT,
                         MEDICATIONS TEXT,
                         CONSTRAINT FK_PATIENT_USER FOREIGN KEY (USER_ID)
                             REFERENCES USERS(USER_ID) ON DELETE CASCADE
);

CREATE TABLE MEDICAL_RECORD (
                                RECORD_ID INT AUTO_INCREMENT PRIMARY KEY,
                                PATIENT_ID INT NOT NULL,
                                NOTES TEXT,
                                TYPE ENUM('Consultation','Lab','Radiology','Discharge','Other') NOT NULL,
                                CREATED_AT DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                CREATED_BY INT NOT NULL,
                                CONSTRAINT FK_MR_PATIENT FOREIGN KEY (PATIENT_ID)
                                    REFERENCES PATIENT(PATIENT_ID),
                                CONSTRAINT FK_MR_CREATOR FOREIGN KEY (CREATED_BY)
                                    REFERENCES USERS(USER_ID)
);

CREATE TABLE MEDICAL_RECORD_DETAIL (
                                       RECORD_DETAIL_ID INT AUTO_INCREMENT PRIMARY KEY,
                                       RECORD_ID INT NOT NULL,
                                       CONTENT TEXT NOT NULL,
                                       CONSTRAINT FK_MRD_RECORD FOREIGN KEY (RECORD_ID)
                                           REFERENCES MEDICAL_RECORD(RECORD_ID) ON DELETE CASCADE
);

CREATE TABLE STAFF (
                       STAFF_ID INT AUTO_INCREMENT PRIMARY KEY,
                       USER_ID INT NOT NULL UNIQUE,
                       DEPARTMENT_ID INT NOT NULL,
                       SHIFT ENUM('Morning','Evening','Night') NOT NULL,
                       CONSTRAINT FK_STAFF_USER FOREIGN KEY (USER_ID)
                           REFERENCES USERS(USER_ID) ON DELETE CASCADE,
                       CONSTRAINT FK_STAFF_DEPT FOREIGN KEY (DEPARTMENT_ID)
                           REFERENCES DEPARTMENT(DEPARTMENT_ID)
);

CREATE TABLE DOCTOR_SLOTS (
                              SLOT_ID INT AUTO_INCREMENT PRIMARY KEY,
                              DOCTOR_ID INT NOT NULL,
                              START_TIME TIME NOT NULL,
                              END_TIME TIME NOT NULL,
                              DATE DATE NOT NULL,
                              IS_BOOKED TINYINT(1) NOT NULL DEFAULT 0,
                              CONSTRAINT CHK_SLOT_TIME CHECK (END_TIME > START_TIME),
                              CONSTRAINT UQ_DOCTOR_SLOT UNIQUE (DOCTOR_ID, DATE, START_TIME),
                              CONSTRAINT FK_SLOT_DOCTOR FOREIGN KEY (DOCTOR_ID)
                                  REFERENCES DOCTOR(DOCTOR_ID) ON DELETE CASCADE
);

CREATE TABLE VERIFICATION_REQUEST (
                                      REQUEST_ID INT AUTO_INCREMENT PRIMARY KEY,
                                      DOCTOR_ID INT NOT NULL,
                                      SPECIALIZATION VARCHAR(100),
                                      ABOUT_ME TEXT,
                                      QUALIFICATION VARCHAR(200),
                                      REQUEST_STATUS ENUM('Pending','Approved','Rejected') NOT NULL DEFAULT 'Pending',
                                      REJECTION_REASON TEXT,
                                      SUBMITTED_DATE DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                      REVIEWED_BY INT,
                                      REVIEWED_DATE DATETIME,
                                      CONSTRAINT FK_VR_DOCTOR FOREIGN KEY (DOCTOR_ID)
                                          REFERENCES DOCTOR(DOCTOR_ID),
                                      CONSTRAINT FK_VR_REVIEWER FOREIGN KEY (REVIEWED_BY)
                                          REFERENCES USERS(USER_ID),
                                      CONSTRAINT CHK_VR_REVIEW CHECK (
                                          (REQUEST_STATUS = 'Pending' AND REVIEWED_BY IS NULL AND REVIEWED_DATE IS NULL)
                                              OR
                                          (REQUEST_STATUS IN ('Approved','Rejected') AND REVIEWED_BY IS NOT NULL AND REVIEWED_DATE IS NOT NULL)
                                          )
);

CREATE TABLE APPOINTMENT (
                             APPOINTMENT_ID INT AUTO_INCREMENT PRIMARY KEY,
                             SLOT_ID INT NOT NULL UNIQUE,
                             DOCTOR_ID INT NOT NULL,
                             PATIENT_ID INT NOT NULL,
                             STATUS ENUM('Scheduled','Completed','Cancelled','No-Show') NOT NULL DEFAULT 'Scheduled',
                             TYPE ENUM('In-Person','Online') NOT NULL DEFAULT 'In-Person',
                             BOOKED_AT DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             BOOKED_BY INT NOT NULL,
                             CONSTRAINT FK_APT_SLOT FOREIGN KEY (SLOT_ID)
                                 REFERENCES DOCTOR_SLOTS(SLOT_ID),
                             CONSTRAINT FK_APT_DOCTOR FOREIGN KEY (DOCTOR_ID)
                                 REFERENCES DOCTOR(DOCTOR_ID),
                             CONSTRAINT FK_APT_PATIENT FOREIGN KEY (PATIENT_ID)
                                 REFERENCES PATIENT(PATIENT_ID),
                             CONSTRAINT FK_APT_BOOKEDBY FOREIGN KEY (BOOKED_BY)
                                 REFERENCES USERS(USER_ID)
);

DELIMITER $$
CREATE TRIGGER TRG_MARK_SLOT_BOOKED
    AFTER INSERT ON APPOINTMENT
    FOR EACH ROW
BEGIN
    UPDATE DOCTOR_SLOTS SET IS_BOOKED = 1 WHERE SLOT_ID = NEW.SLOT_ID;
END$$
DELIMITER ;

DELIMITER $$
CREATE TRIGGER TRG_UNMARK_SLOT_ON_CANCEL
    AFTER UPDATE ON APPOINTMENT
    FOR EACH ROW
BEGIN
    IF NEW.STATUS = 'Cancelled' AND OLD.STATUS != 'Cancelled' THEN
        UPDATE DOCTOR_SLOTS SET IS_BOOKED = 0 WHERE SLOT_ID = NEW.SLOT_ID;
    END IF;
END$$
DELIMITER ;

CREATE TABLE PAYMENT (
                         PAYMENT_ID INT AUTO_INCREMENT PRIMARY KEY,
                         APPOINTMENT_ID INT NOT NULL UNIQUE,
                         AMOUNT DECIMAL(10,2) NOT NULL CHECK (AMOUNT >= 0),
                         TYPE ENUM('Cash','Card','Online') NOT NULL,
                         DATE_CREATED DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         CONSTRAINT FK_PAY_APT FOREIGN KEY (APPOINTMENT_ID)
                             REFERENCES APPOINTMENT(APPOINTMENT_ID) ON DELETE CASCADE
);

CREATE TABLE MEDICINE (
                          MEDICINE_ID INT AUTO_INCREMENT PRIMARY KEY,
                          NAME VARCHAR(100) NOT NULL,
                          BRAND_NAME VARCHAR(100),
                          UNIT ENUM('mg','ml','tablet','capsule','syrup','injection','drops','patch') NOT NULL,
                          POTENCY VARCHAR(50) NOT NULL,
                          STOCK_QUANTITY INT NOT NULL DEFAULT 0
                              CHECK (STOCK_QUANTITY >= 0),
                          CONSTRAINT UQ_MEDICINE UNIQUE (NAME, BRAND_NAME, POTENCY)
);

CREATE TABLE PRESCRIPTION (
                              PRES_ID INT AUTO_INCREMENT PRIMARY KEY,
                              APPOINTMENT_ID INT NOT NULL UNIQUE,
                              PRESCRIBED_AT DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              NOTES TEXT,
                              CONSTRAINT FK_PRES_APT FOREIGN KEY (APPOINTMENT_ID)
                                  REFERENCES APPOINTMENT(APPOINTMENT_ID) ON DELETE CASCADE
);

CREATE TABLE PRESCRIPTION_DETAIL (
                                     PRES_DETAIL_ID INT AUTO_INCREMENT PRIMARY KEY,
                                     PRES_ID INT NOT NULL,
                                     MEDICINE_ID INT NOT NULL,
                                     DOSAGE VARCHAR(50) NOT NULL,
                                     FREQUENCY VARCHAR(50) NOT NULL,
                                     DATE_START DATE NOT NULL,
                                     DATE_END DATE NOT NULL,
                                     CONSTRAINT CHK_PRES_DATES CHECK (DATE_END >= DATE_START),
                                     CONSTRAINT FK_PD_PRES FOREIGN KEY (PRES_ID)
                                         REFERENCES PRESCRIPTION(PRES_ID) ON DELETE CASCADE,
                                     CONSTRAINT FK_PD_MED FOREIGN KEY (MEDICINE_ID)
                                         REFERENCES MEDICINE(MEDICINE_ID)
);

CREATE TABLE BED (
                     BED_ID INT AUTO_INCREMENT PRIMARY KEY,
                     LOCATION VARCHAR(100) NOT NULL,
                     STATUS ENUM('Available','Occupied','Maintenance') NOT NULL DEFAULT 'Available'
);

CREATE TABLE NURSE_PATIENT_ASSIGNMENT (
                                          ASSIGNMENT_ID INT AUTO_INCREMENT PRIMARY KEY,
                                          ASSIGNED_BY INT NOT NULL,
                                          NURSE_ID INT NOT NULL,
                                          PATIENT_ID INT NOT NULL,
                                          BED_ID INT NOT NULL,
                                          IS_ACTIVE TINYINT(1) NOT NULL DEFAULT 1,
                                          START_DATE DATE NOT NULL,
                                          END_DATE DATE,
                                          CONSTRAINT CHK_NPA_DATES CHECK (END_DATE IS NULL OR END_DATE >= START_DATE),
                                          CONSTRAINT UQ_ACTIVE_PATIENT UNIQUE (PATIENT_ID, IS_ACTIVE),
                                          CONSTRAINT FK_NPA_ASSIGNER FOREIGN KEY (ASSIGNED_BY) REFERENCES USERS(USER_ID),
                                          CONSTRAINT FK_NPA_NURSE FOREIGN KEY (NURSE_ID) REFERENCES NURSE(NURSE_ID),
                                          CONSTRAINT FK_NPA_PATIENT FOREIGN KEY (PATIENT_ID) REFERENCES PATIENT(PATIENT_ID),
                                          CONSTRAINT FK_NPA_BED FOREIGN KEY (BED_ID) REFERENCES BED(BED_ID)
);

CREATE TABLE ADMISSION_DISCHARGE_REQUEST (
                                             ORDER_ID INT AUTO_INCREMENT PRIMARY KEY,
                                             PATIENT_ID INT NOT NULL,
                                             DOCTOR_ID INT NOT NULL,
                                             PROCESSED_BY INT,
                                             BED_ID INT,
                                             ORDER_TYPE ENUM('Admission','Discharge') NOT NULL,
                                             ORDER_STATUS ENUM('Pending','Approved','Rejected') NOT NULL DEFAULT 'Pending',
                                             REQUESTED_AT DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                             PROCESSED_AT DATETIME,
                                             CONSTRAINT CHK_ADR_PROCESSED CHECK (
                                                 (ORDER_STATUS = 'Pending' AND PROCESSED_BY IS NULL AND PROCESSED_AT IS NULL)
                                                     OR
                                                 (ORDER_STATUS IN ('Approved','Rejected') AND PROCESSED_BY IS NOT NULL AND PROCESSED_AT IS NOT NULL)
                                                 ),
                                             CONSTRAINT FK_ADR_PATIENT FOREIGN KEY (PATIENT_ID) REFERENCES PATIENT(PATIENT_ID),
                                             CONSTRAINT FK_ADR_DOCTOR FOREIGN KEY (DOCTOR_ID) REFERENCES DOCTOR(DOCTOR_ID),
                                             CONSTRAINT FK_ADR_STAFF FOREIGN KEY (PROCESSED_BY) REFERENCES USERS(USER_ID),
                                             CONSTRAINT FK_ADR_BED FOREIGN KEY (BED_ID) REFERENCES BED(BED_ID)
);