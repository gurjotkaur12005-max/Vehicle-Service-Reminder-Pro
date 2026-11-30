
package service;

import java.util.ArrayList;

import model.Vehicle;
import model.ServiceRecord;
import model.ServiceReminder;

public class ReminderManager {

    private VehicleServiceManager vehicleManager;

    public ReminderManager() {
        vehicleManager = new VehicleServiceManager();
    }

    public void showAllReminders() {

        ArrayList<Vehicle> vehicles = vehicleManager.getAllVehicles();

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }

        for (Vehicle vehicle : vehicles) {

            ArrayList<ServiceRecord> records =
                    vehicleManager.getServiceHistory(vehicle.getVehicleId());

            if (records.isEmpty()) {
                System.out.println("\nVehicle: " + vehicle.getRegistrationNo());
                System.out.println("No service history available.");
                continue;
            }

            ServiceRecord lastRecord = records.get(0);

            for (ServiceRecord record : records) {
                if (record.getServiceDate().isAfter(lastRecord.getServiceDate())) {
                    lastRecord = record;
                }
            }

            ServiceReminder reminder =
                    new ServiceReminder(vehicle, lastRecord);

            System.out.println("\n-----------------------------");
            System.out.println("Vehicle: " + vehicle.getRegistrationNo());

            reminder.displayReminder(vehicle.getCurrentOdometer());
        }
    }
}
