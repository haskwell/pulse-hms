package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IAdminRepository {
    Response<List<Integer>> getUserCount();
}