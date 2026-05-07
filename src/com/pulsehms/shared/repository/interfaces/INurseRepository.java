package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.Nurse;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface INurseRepository {
    Response<List<Nurse>> getAllNurses();
    Response<List<Nurse>> searchNurses(String query);
    Response<Nurse> addNurse(Nurse nurse);
    Response<Nurse> updateNurse(Nurse nurse);
    Response<List<Nurse>> getAvailableNurses();
}