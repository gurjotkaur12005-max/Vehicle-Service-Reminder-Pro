package model;
public class Owner {

    private int ownerId;
    private String ownerName;
    private String contact;

    // Constructor
    public Owner(int ownerId, String ownerName, String contact) {
        this.ownerId = ownerId;
        this.ownerName = ownerName;
        this.contact = contact;
    }

    // Getters and Setters
    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
