package com.pulsehms.shared.repository.repositories;

import com.pulsehms.shared.repository.interfaces.IAdminRepository;
import com.pulsehms.shared.util.Response;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository extends BaseRepository implements IAdminRepository {

    public AdminRepository(){
        super();
    }

    public Response<List<Integer>> getUserCount() {
        String query = "SELECT " +
                "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Admin') as admin_count, " +
                "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Doctor') as doctor_count, " +
                "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Nurse') as nurse_count, " +
                "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Staff') as staff_count, " +
                "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Patient') as patient_count, " +
                "(SELECT COUNT(*) FROM USERS) as total_count";

        List<Integer> counts = new ArrayList<>();

        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                counts.add(rs.getInt("admin_count"));
                counts.add(rs.getInt("doctor_count"));
                counts.add(rs.getInt("nurse_count"));
                counts.add(rs.getInt("staff_count"));
                counts.add(rs.getInt("patient_count"));
                counts.add(rs.getInt("total_count"));
            }

            return new Response<>(true, "User counts retrieved successfully", counts);

        } catch (Exception e) {
            return new Response<>(false, "Error retrieving user counts: " + e.getMessage(), null);
        }
    }

}
