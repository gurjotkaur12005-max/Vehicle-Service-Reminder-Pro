
package model;

public class Bike extends Vehicle {

    public Bike(String registrationNo, String ownerName,
            String contact, String model,
            int serviceIntervalKm, int serviceIntervalMonths,
            int currentOdometer) {

        super(registrationNo, ownerName, contact, model,
                "Bike", serviceIntervalKm,
                serviceIntervalMonths, currentOdometer);
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }

    public void displayDetails() {
        System.out.println("Vehicle Type: Bike");
        System.out.println("Registration: " + getRegistrationNo());
        System.out.println("Owner: " + getOwnerName());
        System.out.println("Model: " + getModel());
    }
}

