package com.pulsehms.admin.ui.addUserUI;

import javafx.event.ActionEvent;

public interface AddUser {
    void onSaveClick(ActionEvent event);
    void onCancelClick(ActionEvent event);
    void closeWindow();
    void showStatus(String message, boolean success);
}
