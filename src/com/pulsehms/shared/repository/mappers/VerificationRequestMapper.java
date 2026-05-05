package com.pulsehms.shared.repository.mappers;

import com.pulsehms.shared.model.VerificationRequest;
import java.sql.ResultSet;

public class VerificationRequestMapper {

    public static VerificationRequest map(ResultSet rs) throws Exception {
        VerificationRequest request = new VerificationRequest();
        request.setRequestID(rs.getInt("REQUEST_ID"));
        request.setDoctorID(rs.getInt("DOCTOR_ID"));
        request.setOldSpecialization(rs.getString("OLD_SPECIALIZATION"));
        request.setSpecialization(rs.getString("SPECIALIZATION"));
        request.setOldQualification(rs.getString("OLD_QUALIFICATION"));
        request.setQualification(rs.getString("QUALIFICATION"));
        request.setOldConsultationFee(rs.getDouble("OLD_CONSULTATION_FEE"));
        request.setConsultationFee(rs.getDouble("CONSULTATION_FEE"));
        request.setOldAboutMe(rs.getString("OLD_ABOUT_ME"));
        request.setAboutMe(rs.getString("ABOUT_ME"));
        request.setRequestStatus(rs.getString("REQUEST_STATUS"));
        request.setRejectionReason(rs.getString("REJECTION_REASON"));

        if (rs.getTimestamp("SUBMITTED_DATE") != null) {
            request.setSubmittedDate(rs.getTimestamp("SUBMITTED_DATE").toLocalDateTime());
        }
        if (rs.getTimestamp("REVIEWED_DATE") != null) {
            request.setReviewedDate(rs.getTimestamp("REVIEWED_DATE").toLocalDateTime());
        }

        request.setReviewedBy(rs.getInt("REVIEWED_BY"));

        return request;
    }
}