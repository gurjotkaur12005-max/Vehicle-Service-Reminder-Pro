
package service;

import java.util.ArrayList;

import model.Vehicle;
import model.ServiceRecord;

public class ReportManager {

    private VehicleServiceManager vehicleManager;

    public ReportManager() {
        vehicleManager = new VehicleServiceManager();
    }

    // Display all registered vehicles
    public void showVehicleReport() {

        ArrayList<Vehicle> vehicles = vehicleManager.getAllVehicles();

        System.out.println("\n===== VEHICLE REPORT =====");

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        for (Vehicle vehicle : vehicles) {

            System.out.println("\nRegistration: " + vehicle.getRegistrationNo());
            System.out.println("Owner: " + vehicle.getOwnerName());
            System.out.println("Model: " + vehicle.getModel());
            System.out.println("Type: " + vehicle.getVehicleType());
        }
    }

    // Display maintenance cost report
    public void showMaintenanceReport(int vehicleId) {

        double totalCost =
                vehicleManager.getTotalMaintenanceCost(vehicleId);

        System.out.println("\n===== MAINTENANCE REPORT =====");
        System.out.println("Total Maintenance Cost: Rs. " + totalCost);
    }

    // Display service history report
    public void showServiceHistoryReport(int vehicleId) {

        ArrayList<ServiceRecord> records =
                vehicleManager.getServiceHistory(vehicleId);

        System.out.println("\n===== SERVICE HISTORY REPORT =====");

        if (records.isEmpty()) {
            System.out.println("No service records found.");
            return;
        }

        for (ServiceRecord record : records) {

            System.out.println("\nService Date: " + record.getServiceDate());
            System.out.println("Odometer: " + record.getOdometerReading());
            System.out.println("Cost: Rs. " + record.getMaintenanceCost());
            System.out.println("Description: " + record.getServiceDescription());
        }
    }
}
