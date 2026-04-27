package com.pulsehms.util;

import com.pulsehms.model.User;

public class Session {
    private static User currentUser;

    private Session() {}

    public static User getCurrentUser()          { return currentUser; }
    public static void setCurrentUser(User user) { currentUser = user; }
    public static void logout()                  { currentUser = null; }
    public static boolean isLoggedIn()           { return currentUser != null; }
    public static String getCurrentUserRole() {
        return currentUser != null ? currentUser.getRole() : null;
    }
}
