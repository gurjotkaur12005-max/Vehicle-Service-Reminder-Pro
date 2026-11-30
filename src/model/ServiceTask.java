
package model;

import java.time.LocalDate;

public class ServiceTask {

    private int taskId;
    private int vehicleId;
    private String taskDescription;
    private LocalDate scheduledDate;
    private String status;

    // Constructor
    public ServiceTask(int vehicleId, String taskDescription,
            LocalDate scheduledDate, String status) {

        this.vehicleId = vehicleId;
        this.taskDescription = taskDescription;
        this.scheduledDate = scheduledDate;
        this.status = status;
    }

    // Getters and Setters

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    public void setScheduledDate(LocalDate scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
