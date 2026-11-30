
import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;

import model.Vehicle;
import model.Car;
import model.Bike;
import model.ServiceRecord;

import service.VehicleServiceManager;
import service.ReminderManager;
import service.ReportManager;

import utility.FileManager;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleServiceManager vehicleManager = new VehicleServiceManager();
        ReminderManager reminderManager = new ReminderManager();
        ReportManager reportManager = new ReportManager();
        FileManager fileManager = new FileManager();

        int choice;

        // Welcome Screen
        System.out.println("\n==============================================");
        System.out.println("       VEHICLE SERVICE REMINDER PRO");
        System.out.println("       Smart Vehicle Maintenance System");
        System.out.println("==============================================");
        System.out.println("       Manage | Monitor | Maintain");
        System.out.println("==============================================");

        do {

            // Main Menu
            System.out.println("\n--------------- MAIN MENU ----------------");
            System.out.println("1.  Register New Vehicle");
            System.out.println("2.  View All Vehicles");
            System.out.println("3.  Search Vehicle");
            System.out.println("4.  Update Vehicle Details");
            System.out.println("5.  Delete Vehicle");
            System.out.println("------------------------------------------");
            System.out.println("6.  Add Service Record");
            System.out.println("7.  View Service History");
            System.out.println("8.  Check Service Reminders");
            System.out.println("------------------------------------------");
            System.out.println("9.  Generate Vehicle Report");
            System.out.println("10. Maintenance Cost Report");
            System.out.println("11. Export Report to File");
            System.out.println("------------------------------------------");
            System.out.println("0.  Exit");
            System.out.println("------------------------------------------");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n===== REGISTER NEW VEHICLE =====");

                    System.out.print("Enter Registration Number: ");
                    String reg = sc.nextLine();

                    System.out.print("Enter Owner Name: ");
                    String owner = sc.nextLine();

                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();

                    System.out.print("Enter Model: ");
                    String model = sc.nextLine();

                    System.out.print("Enter Vehicle Type (Car/Bike): ");
                    String type = sc.nextLine();

                    if (!type.equalsIgnoreCase("Car")
                            && !type.equalsIgnoreCase("Bike")) {
                        System.out.println("Invalid vehicle type. Enter Car or Bike.");
                        break;
                    }

                    System.out.print("Enter Service Interval (KM): ");
                    int km = sc.nextInt();

                    System.out.print("Enter Service Interval (Months): ");
                    int months = sc.nextInt();

                    System.out.print("Enter Current Odometer: ");
                    int odometer = sc.nextInt();
                    sc.nextLine();

                    Vehicle vehicle;

                    if (type.equalsIgnoreCase("Car")) {
                        vehicle = new Car(reg, owner, contact, model,
                                km, months, odometer);
                    } else {
                        vehicle = new Bike(reg, owner, contact, model,
                                km, months, odometer);
                    }

                    if (vehicleManager.addVehicle(vehicle)) {
                        System.out.println("\nVehicle registered successfully!");
                    } else {
                        System.out.println("\nVehicle registration failed.");
                    }

                    break;

                case 2:

                    System.out.println("\n========== ALL REGISTERED VEHICLES ==========");

                    ArrayList<Vehicle> vehicles =
                            vehicleManager.getAllVehicles();

                    if (vehicles.isEmpty()) {
                        System.out.println("No vehicles registered.");
                    } else {

                        for (Vehicle v : vehicles) {

                            System.out.println("\nRegistration: " + v.getRegistrationNo());
                            System.out.println("Owner: " + v.getOwnerName());
                            System.out.println("Model: " + v.getModel());
                            System.out.println("Type: " + v.getVehicleType());
                            System.out.println("------------------------------------------");
                        }

                        System.out.println("Total Vehicles: " + vehicles.size());
                    }

                    break;

                case 3:

                    System.out.println("\n========== SEARCH VEHICLE ==========");

                    System.out.print("Enter Registration Number: ");
                    String searchReg = sc.nextLine();

                    Vehicle found = vehicleManager.searchVehicle(searchReg);

                    if (found != null) {
                        System.out.println("\nVehicle Found!");
                        System.out.println("Registration: " + found.getRegistrationNo());
                        System.out.println("Owner: " + found.getOwnerName());
                        System.out.println("Model: " + found.getModel());
                        System.out.println("Type: " + found.getVehicleType());
                    } else {
                        System.out.println("Vehicle not found.");
                    }

                    break;

                case 4:

                    System.out.println("\n========== UPDATE VEHICLE ==========");

                    System.out.print("Enter Registration Number: ");
                    String updateReg = sc.nextLine();

                    Vehicle oldVehicle = vehicleManager.searchVehicle(updateReg);

                    if (oldVehicle != null) {

                        System.out.print("Enter New Owner Name: ");
                        oldVehicle.setOwnerName(sc.nextLine());

                        System.out.print("Enter New Contact: ");
                        oldVehicle.setContact(sc.nextLine());

                        System.out.print("Enter New Model: ");
                        oldVehicle.setModel(sc.nextLine());

                        System.out.print("Enter New Current Odometer: ");
                        oldVehicle.setCurrentOdometer(sc.nextInt());
                        sc.nextLine();

                        if (vehicleManager.updateVehicle(oldVehicle)) {
                            System.out.println("Vehicle updated successfully!");
                        } else {
                            System.out.println("Vehicle update failed.");
                        }

                    } else {
                        System.out.println("Vehicle not found.");
                    }

                    break;

                case 5:

                    System.out.println("\n========== DELETE VEHICLE ==========");

                    System.out.print("Enter Registration Number: ");
                    String deleteReg = sc.nextLine();

                    if (vehicleManager.deleteVehicle(deleteReg)) {
                        System.out.println("Vehicle deleted successfully!");
                    } else {
                        System.out.println("Vehicle not found.");
                    }

                    break;

                case 6:

                    System.out.println("\n========== ADD SERVICE RECORD ==========");

                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Service Date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter Odometer Reading: ");
                    int reading = sc.nextInt();

                    System.out.print("Enter Maintenance Cost: ");
                    double cost = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Service Description: ");
                    String description = sc.nextLine();

                    ServiceRecord record = new ServiceRecord(
                            vehicleId, date, reading, cost, description);

                    if (vehicleManager.addServiceRecord(record)) {
                        System.out.println("\nService record added successfully!");
                    } else {
                        System.out.println("\nCould not add service record.");
                    }

                    break;

                case 7:

                    System.out.println("\n========== SERVICE HISTORY ==========");

                    System.out.print("Enter Vehicle ID: ");
                    int historyId = sc.nextInt();

                    ArrayList<ServiceRecord> history =
                            vehicleManager.getServiceHistory(historyId);

                    if (history.isEmpty()) {
                        System.out.println("No service records found.");
                    } else {

                        for (ServiceRecord r : history) {

                            System.out.println("\nService Date: " + r.getServiceDate());
                            System.out.println("Odometer: " + r.getOdometerReading());
                            System.out.println("Maintenance Cost: Rs. " + r.getMaintenanceCost());
                            System.out.println("Description: " + r.getServiceDescription());
                            System.out.println("------------------------------------------");
                        }
                    }

                    break;

                case 8:

                    System.out.println("\n========== SERVICE REMINDERS ==========");

                    reminderManager.showAllReminders();

                    break;

                case 9:

                    System.out.println("\n========== VEHICLE REPORT ==========");

                    reportManager.showVehicleReport();

                    break;

                case 10:

                    System.out.println("\n========== MAINTENANCE COST REPORT ==========");

                    System.out.print("Enter Vehicle ID: ");
                    int reportId = sc.nextInt();

                    reportManager.showMaintenanceReport(reportId);

                    break;

                case 11:

                    System.out.println("\n========== EXPORT REPORT ==========");

                    fileManager.exportReport();

                    break;

                case 0:

                    System.out.println("\n==============================================");
                    System.out.println("   Thank You for Using Vehicle Service");
                    System.out.println("              Reminder Pro!");
                    System.out.println("          Have a Great Day!");
                    System.out.println("==============================================");

                    break;

                default:

                    System.out.println("\nInvalid choice! Please select a valid option.");
            }

        } while (choice != 0);

        sc.close();
    }
}
