
package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ServiceReminder {

    private int vehicleId;
    private LocalDate nextServiceDate;
    private int nextServiceMileage;

    // Constructor
    public ServiceReminder(Vehicle vehicle, ServiceRecord lastRecord) {

        this.vehicleId = vehicle.getVehicleId();

        // Calculate next service date
        this.nextServiceDate = lastRecord.getServiceDate()
                .plusMonths(vehicle.getServiceIntervalMonths());

        // Calculate next service mileage
        this.nextServiceMileage = lastRecord.getOdometerReading()
                + vehicle.getServiceIntervalKm();
    }

    // Getters
    public int getVehicleId() {
        return vehicleId;
    }

    public LocalDate getNextServiceDate() {
        return nextServiceDate;
    }

    public int getNextServiceMileage() {
        return nextServiceMileage;
    }

    // Check service status
    public String getStatus(int currentOdometer) {

        LocalDate today = LocalDate.now();

        boolean dateOverdue = today.isAfter(nextServiceDate);
        boolean mileageOverdue = currentOdometer >= nextServiceMileage;

        if (dateOverdue || mileageOverdue) {
            return "OVERDUE";
        }

        long daysLeft = ChronoUnit.DAYS.between(
                today, nextServiceDate);

        int kmLeft = nextServiceMileage - currentOdometer;

        if (daysLeft <= 30 || kmLeft <= 500) {
            return "DUE SOON";
        }

        return "UPCOMING";
    }

    // Display reminder
    public void displayReminder(int currentOdometer) {

        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Next Service Date: " + nextServiceDate);
        System.out.println("Next Service Mileage: "
                + nextServiceMileage + " km");
        System.out.println("Service Status: "
                + getStatus(currentOdometer));
    }
}
