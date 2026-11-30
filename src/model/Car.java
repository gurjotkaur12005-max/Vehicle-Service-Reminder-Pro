package model;


public class Car extends Vehicle {

    public Car(String registrationNo, String ownerName,
            String contact, String model,
            int serviceIntervalKm, int serviceIntervalMonths,
            int currentOdometer) {

        super(registrationNo, ownerName, contact, model,
                "Car", serviceIntervalKm,
                serviceIntervalMonths, currentOdometer);
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }

    public void displayDetails() {
        System.out.println("Vehicle Type: Car");
        System.out.println("Registration: " + getRegistrationNo());
        System.out.println("Owner: " + getOwnerName());
        System.out.println("Model: " + getModel());
    }
}
