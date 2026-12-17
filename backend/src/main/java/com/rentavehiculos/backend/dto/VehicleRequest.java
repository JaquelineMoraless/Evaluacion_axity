
package com.rentavehiculos.backend.dto;

import java.math.BigDecimal;

public class VehicleRequest {

    private Integer categoryId;
    private String brand;
    private String model;
    private Integer year;
    private String licensePlate;
    private String color;
    private BigDecimal dailyRate;
    private Boolean hasMechanicalIssues;
    private String notes;

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public BigDecimal getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(BigDecimal dailyRate) {
        this.dailyRate = dailyRate;
    }

    public Boolean getHasMechanicalIssues() {
        return hasMechanicalIssues;
    }

    public void setHasMechanicalIssues(Boolean hasMechanicalIssues) {
        this.hasMechanicalIssues = hasMechanicalIssues;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}

