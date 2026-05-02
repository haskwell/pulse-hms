package com.pulsehms.shared.model;

import java.time.LocalDateTime;

public class User {
    private int userID;
    private String username;
    private String firstName;
    private String lastName;
    private String cnic;
    private String email;
    private String phoneNumber;
    private String passwordHash;
    private String gender;
    private String role;
    private boolean isActive;
    private LocalDateTime createdDate;

    // Full Constructor
    public User(int userID, String username, String firstName, String lastName, String cnic,
                String email, String phoneNumber, String password_hash,
                String gender, String role, boolean isActive) {
        this.userID = userID;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.cnic = cnic;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.passwordHash = password_hash;
        this.gender = gender;
        this.role = role;
        this.isActive = isActive;
    }

    public User() {
    }

    // ── Getters and Setters ────────────────────────────────────────

    public void setDateCreated(LocalDateTime dateCreated) {
        this.createdDate = dateCreated;
    }

    public LocalDateTime getDateCreated() {
        return createdDate;
    }

    public int getUserID() { return userID; }
    public void setUserID(int userID) { this.userID = userID; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    /**
     * Convenience getter used by the TableView "Full Name" column.
     * PropertyValueFactory("fullName") will call this automatically.
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getCnic() { return cnic; }
    public void setCnic(String cnic) { this.cnic = cnic; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String password_hash) { this.passwordHash = password_hash; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}