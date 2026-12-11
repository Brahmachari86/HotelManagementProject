package service;



import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import model.Room;
import validation.InputValidator;
import validation.ConsoleInput;

public class RoomService {

    private Map<Integer, Room> rooms = new HashMap<>();

    private Scanner sc;

    public RoomService(Scanner sc) {
        this.sc = sc;
    }

    // View Rooms
    public void viewRooms() {

        if (rooms.isEmpty()) {
            System.out.println("No rooms available!");
            return;
        }

        System.out.println("\n========== ROOM DETAILS ==========");

        for (Room room : rooms.values()) {
            System.out.println(room);
        }
    }

    // Add Room
    public void addRoom() {

        // Room ID validation
        int id = ConsoleInput.readPositiveInt(
                sc, "Enter Room ID: "
        );

        while (rooms.containsKey(id)) {

            System.out.println("Room ID already exists!");

            id = ConsoleInput.readPositiveInt(
                    sc, "Enter another Room ID: "
            );
        }

        // Room Number validation
        int roomNumber = ConsoleInput.readPositiveInt(
                sc, "Enter Room Number: "
        );

        while (true) {

            boolean exists = false;

            for (Room room : rooms.values()) {

                if (room.getRoomNumber() == roomNumber) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                break;
            }

            System.out.println("Room number already exists!");

            roomNumber = ConsoleInput.readPositiveInt(
                    sc, "Enter another Room Number: "
            );
        }

        // Room Type validation
        String roomType;

        while (true) {

            System.out.print("Enter Room Type (AC/NON-AC/DELUXE): ");

            roomType = sc.nextLine().trim().toUpperCase();

            if (InputValidator.validateRoomType(roomType)) {
                break;
            }

            System.out.println("Invalid room type! Try again.");
        }

        // Create Room object
        Room room = new Room(id, roomNumber, roomType);

        // Store Room
        rooms.put(id, room);

        System.out.println("Room added successfully!");
        System.out.println(room);
    }

    // Find Room
    public Room findRoom(int roomId) {

        return rooms.get(roomId);
    }
}