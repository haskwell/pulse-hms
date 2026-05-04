package com.pulsehms.shared.model;

public class Bed {
    private int bedId;
    private String location;
    private String status; // Available, Occupied, Maintenance

    public Bed(int bedId, String location, String status) {
        this.bedId = bedId;
        this.location = location;
        this.status = status;
    }

    public int getBedId() { return bedId; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }

    public void setBedId(int bedId) { this.bedId = bedId; }
    public void setLocation(String location) { this.location = location; }
    public void setStatus(String status) { this.status = status; }
}
