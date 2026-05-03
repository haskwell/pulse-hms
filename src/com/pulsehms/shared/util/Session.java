package com.pulsehms.shared.util;

import com.pulsehms.shared.model.*;

public class Session {
    private static Object currentUser;

    private Session() {}

    // Generic method to get current user as specific type
    public static <T extends User> T getCurrentUser(Class<T> type) {
        return type.isInstance(currentUser) ? type.cast(currentUser) : null;
    }

    // Convenience methods for specific user types
    public static Doctor getCurrentDoctor() {
        return currentUser instanceof Doctor ? (Doctor) currentUser : null;
    }
    
    public static Nurse getCurrentNurse() {
        return currentUser instanceof Nurse ? (Nurse) currentUser : null;
    }
    
    public static Staff getCurrentStaff() {
        return currentUser instanceof Staff ? (Staff) currentUser : null;
    }
    
    public static Patient getCurrentPatient() {
        return currentUser instanceof Patient ? (Patient) currentUser : null;
    }

    // Backward compatibility method
    public static User getCurrentUser() {
        return (User) currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }
    
    public static void logout() {
        currentUser = null;
    }
}
