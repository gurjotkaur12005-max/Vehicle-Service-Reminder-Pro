
package utility;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import model.Vehicle;
import model.ServiceRecord;
import service.VehicleServiceManager;

public class FileManager {

    private VehicleServiceManager vehicleManager;

    public FileManager() {
        vehicleManager = new VehicleServiceManager();
    }

    // Export vehicle and service details to a text file
    public void exportReport() {

        ArrayList<Vehicle> vehicles = vehicleManager.getAllVehicles();

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("VehicleServiceReport.txt"))) {

            writer.write("===== VEHICLE SERVICE REPORT =====");
            writer.newLine();

            for (Vehicle vehicle : vehicles) {

                writer.newLine();
                writer.write("Registration: " + vehicle.getRegistrationNo());
                writer.newLine();

                writer.write("Owner: " + vehicle.getOwnerName());
                writer.newLine();

                writer.write("Model: " + vehicle.getModel());
                writer.newLine();

                writer.write("Vehicle Type: " + vehicle.getVehicleType());
                writer.newLine();

                ArrayList<ServiceRecord> records =
                        vehicleManager.getServiceHistory(vehicle.getVehicleId());

                writer.write("--- Service History ---");
                writer.newLine();

                if (records.isEmpty()) {
                    writer.write("No service history available.");
                    writer.newLine();
                }

                for (ServiceRecord record : records) {

                    writer.write("Date: " + record.getServiceDate());
                    writer.newLine();

                    writer.write("Cost: Rs. " + record.getMaintenanceCost());
                    writer.newLine();

                    writer.write("Description: " + record.getServiceDescription());
                    writer.newLine();
                }

                writer.write("-----------------------------");
                writer.newLine();
            }

            System.out.println("Report exported successfully!");

        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
        }
    }
}
