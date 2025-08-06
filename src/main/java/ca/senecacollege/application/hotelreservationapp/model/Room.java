package ca.senecacollege.application.hotelreservationapp.model;

public class Room {
    private String roomType;
    private double price;

    public Room(String roomType, double price) {
        this.roomType = roomType;
        this.price = price;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        // This is what will be displayed in the ComboBox
        return String.format("%s ($%.2f)", roomType, price);
    }
}