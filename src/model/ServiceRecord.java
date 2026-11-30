
package model;

import java.time.LocalDate;

public class ServiceRecord {

    private int recordId;
    private int vehicleId;
    private LocalDate serviceDate;
    private int odometerReading;
    private double maintenanceCost;
    private String serviceDescription;

    // Constructor
    public ServiceRecord(int vehicleId, LocalDate serviceDate,
            int odometerReading, double maintenanceCost,
            String serviceDescription) {

        this.vehicleId = vehicleId;
        this.serviceDate = serviceDate;
        this.odometerReading = odometerReading;
        this.maintenanceCost = maintenanceCost;
        this.serviceDescription = serviceDescription;
    }

    // Getters and Setters
    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public int getOdometerReading() {
        return odometerReading;
    }

    public void setOdometerReading(int odometerReading) {
        this.odometerReading = odometerReading;
    }

    public double getMaintenanceCost() {
        return maintenanceCost;
    }

    public void setMaintenanceCost(double maintenanceCost) {
        this.maintenanceCost = maintenanceCost;
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    public void setServiceDescription(String serviceDescription) {
        this.serviceDescription = serviceDescription;
    }
}
