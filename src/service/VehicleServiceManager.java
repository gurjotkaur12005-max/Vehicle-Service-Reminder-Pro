
package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import database.DatabaseConnection;
import model.Vehicle;
import model.ServiceRecord;

public class VehicleServiceManager {

    // Add a new vehicle
    public boolean addVehicle(Vehicle vehicle) {

        String sql = "INSERT INTO vehicles (registration_no, owner_name, contact, model, vehicle_type, service_interval_km, service_interval_months, current_odometer) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehicle.getRegistrationNo());
            ps.setString(2, vehicle.getOwnerName());
            ps.setString(3, vehicle.getContact());
            ps.setString(4, vehicle.getModel());
            ps.setString(5, vehicle.getVehicleType());
            ps.setInt(6, vehicle.getServiceIntervalKm());
            ps.setInt(7, vehicle.getServiceIntervalMonths());
            ps.setInt(8, vehicle.getCurrentOdometer());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Get all vehicles
    public ArrayList<Vehicle> getAllVehicles() {

        ArrayList<Vehicle> vehicles = new ArrayList<>();

        String sql = "SELECT * FROM vehicles";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Vehicle vehicle = new Vehicle(
                    rs.getString("registration_no"),
                    rs.getString("owner_name"),
                    rs.getString("contact"),
                    rs.getString("model"),
                    rs.getString("vehicle_type"),
                    rs.getInt("service_interval_km"),
                    rs.getInt("service_interval_months"),
                    rs.getInt("current_odometer")
                );

                vehicle.setVehicleId(rs.getInt("vehicle_id"));
                vehicles.add(vehicle);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return vehicles;
    }

    // Search vehicle
    public Vehicle searchVehicle(String registrationNo) {

        String sql = "SELECT * FROM vehicles WHERE registration_no = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, registrationNo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Vehicle vehicle = new Vehicle(
                        rs.getString("registration_no"),
                        rs.getString("owner_name"),
                        rs.getString("contact"),
                        rs.getString("model"),
                        rs.getString("vehicle_type"),
                        rs.getInt("service_interval_km"),
                        rs.getInt("service_interval_months"),
                        rs.getInt("current_odometer")
                    );

                    vehicle.setVehicleId(rs.getInt("vehicle_id"));
                    return vehicle;
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // Update vehicle
    public boolean updateVehicle(Vehicle vehicle) {

        String sql = "UPDATE vehicles SET owner_name=?, contact=?, model=?, vehicle_type=?, service_interval_km=?, service_interval_months=?, current_odometer=? WHERE registration_no=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehicle.getOwnerName());
            ps.setString(2, vehicle.getContact());
            ps.setString(3, vehicle.getModel());
            ps.setString(4, vehicle.getVehicleType());
            ps.setInt(5, vehicle.getServiceIntervalKm());
            ps.setInt(6, vehicle.getServiceIntervalMonths());
            ps.setInt(7, vehicle.getCurrentOdometer());
            ps.setString(8, vehicle.getRegistrationNo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Delete vehicle
    public boolean deleteVehicle(String registrationNo) {

        String sql = "DELETE FROM vehicles WHERE registration_no = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, registrationNo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Add service record
    public boolean addServiceRecord(ServiceRecord record) {

        String sql = "INSERT INTO service_records (vehicle_id, service_date, odometer_reading, maintenance_cost, service_description) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, record.getVehicleId());
            ps.setDate(2, java.sql.Date.valueOf(record.getServiceDate()));
            ps.setInt(3, record.getOdometerReading());
            ps.setDouble(4, record.getMaintenanceCost());
            ps.setString(5, record.getServiceDescription());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Get service history of a vehicle
    public ArrayList<ServiceRecord> getServiceHistory(int vehicleId) {

        ArrayList<ServiceRecord> records = new ArrayList<>();

        String sql = "SELECT * FROM service_records WHERE vehicle_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ServiceRecord record = new ServiceRecord(
                        rs.getInt("vehicle_id"),
                        rs.getDate("service_date").toLocalDate(),
                        rs.getInt("odometer_reading"),
                        rs.getDouble("maintenance_cost"),
                        rs.getString("service_description")
                    );

                    record.setRecordId(rs.getInt("record_id"));
                    records.add(record);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return records;
    }

    // Calculate total maintenance cost
    public double getTotalMaintenanceCost(int vehicleId) {

        String sql = "SELECT SUM(maintenance_cost) FROM service_records WHERE vehicle_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return 0.0;
    }
}
