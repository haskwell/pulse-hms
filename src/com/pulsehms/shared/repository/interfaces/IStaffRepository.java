package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.Staff;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IStaffRepository {
    Response<List<Staff>> getAllStaff();
    Response<List<Staff>> searchStaff(String query);
    Response<Staff> addStaff(Staff staff);
    Response<Staff> updateStaff(Staff staff);
}