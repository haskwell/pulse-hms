package com.pulsehms.shared.model;

public class Medicine {
    private int medicineID;
    private String name;
    private String brandName;
    private String unit;
    private String potency;
    private int stockQuantity;

    public Medicine() {
    }

    public Medicine(int medicineID, String name, String brandName, String unit, String potency, int stockQuantity) {
        this.medicineID = medicineID;
        this.name = name;
        this.brandName = brandName;
        this.unit = unit;
        this.potency = potency;
        this.stockQuantity = stockQuantity;
    }

    public int getMedicineID() {
        return medicineID;
    }

    public void setMedicineID(int medicineID) {
        this.medicineID = medicineID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getPotency() {
        return potency;
    }

    public void setPotency(String potency) {
        this.potency = potency;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    @Override
    public String toString() {
        return name + " (" + brandName + ") " + potency + " " + unit;
    }
}
