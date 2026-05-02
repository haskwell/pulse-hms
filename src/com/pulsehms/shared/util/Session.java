package com.pulsehms.shared.util;

import com.pulsehms.shared.model.User;

public class Session {
    private static User currentUser;

    private Session() {}

    public static User getCurrentUser()          { return currentUser; }
    public static void setCurrentUser(User user) { currentUser = user; }
    public static void logout()                  { currentUser = null; }
}
