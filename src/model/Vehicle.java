package model;

public class Vehicle {

    private int vehicleId;
    private String registrationNo;
    private String ownerName;
    private String contact;
    private String model;
    private String vehicleType;
    private int serviceIntervalKm;
    private int serviceIntervalMonths;
    private int currentOdometer;

    // Constructor
    public Vehicle(String registrationNo, String ownerName,
            String contact, String model, String vehicleType,
            int serviceIntervalKm, int serviceIntervalMonths,
            int currentOdometer) {

        this.registrationNo = registrationNo;
        this.ownerName = ownerName;
        this.contact = contact;
        this.model = model;
        this.vehicleType = vehicleType;
        this.serviceIntervalKm = serviceIntervalKm;
        this.serviceIntervalMonths = serviceIntervalMonths;
        this.currentOdometer = currentOdometer;
    }

    // Getters and Setters

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getRegistrationNo() {
        return registrationNo;
    }

    public void setRegistrationNo(String registrationNo) {
        this.registrationNo = registrationNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getServiceIntervalKm() {
        return serviceIntervalKm;
    }

    public void setServiceIntervalKm(int serviceIntervalKm) {
        this.serviceIntervalKm = serviceIntervalKm;
    }

    public int getServiceIntervalMonths() {
        return serviceIntervalMonths;
    }

    public void setServiceIntervalMonths(int serviceIntervalMonths) {
        this.serviceIntervalMonths = serviceIntervalMonths;
    }

    public int getCurrentOdometer() {
        return currentOdometer;
    }

    public void setCurrentOdometer(int currentOdometer) {
        this.currentOdometer = currentOdometer;
    }
}
