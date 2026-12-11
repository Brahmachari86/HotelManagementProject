package model;

public class Room {

    private int roomId;
    private int roomNumber;
    private String roomType;
    private double pricePerDay;
    private boolean available;

    public Room(int roomId, int roomNumber, String roomType) {

        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType.toUpperCase();

        switch (this.roomType) {

            case "NON-AC":
                this.pricePerDay = 1000;
                break;

            case "AC":
                this.pricePerDay = 1500;
                break;

            case "DELUXE":
                this.pricePerDay = 2500;
                break;

            default:
                throw new IllegalArgumentException("Invalid room type!");
        }

        this.available = true;
    }

    public int getRoomId() {
        return roomId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Room ID: " + roomId +
                ", Room Number: " + roomNumber +
                ", Type: " + roomType +
                ", Price Per Day: ₹" + pricePerDay +
                ", Available: " + available;
    }
}