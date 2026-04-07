import java.io.*;
import java.util.*;

class UseCase12DataPersistenceRecovery {
    static Map<String, String> bookings = new HashMap<>();
    static Map<String, Integer> inventory = new HashMap<>();
    static final String FILE_NAME = "data.ser";

    public static void main(String[] args) {
        loadData();

        inventory.putIfAbsent("Single", 2);

        bookRoom("B101", "Single");
        bookRoom("B102", "Single");

        saveData();

        System.out.println("System Restarting...\n");

        bookings.clear();
        inventory.clear();

        loadData();

        System.out.println("Recovered Bookings: " + bookings);
        System.out.println("Recovered Inventory: " + inventory);
    }

    static void bookRoom(String bookingId, String roomType) {
        if (inventory.get(roomType) > 0) {
            bookings.put(bookingId, roomType);
            inventory.put(roomType, inventory.get(roomType) - 1);
            System.out.println("Booked: " + bookingId);
        } else {
            System.out.println("No rooms available");
        }
    }

    static void saveData() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            oos.writeObject(bookings);
            oos.writeObject(inventory);
            oos.close();
            System.out.println("Data Saved");
        } catch (Exception e) {
            System.out.println("Error Saving Data");
        }
    }

    static void loadData() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME));
            bookings = (Map<String, String>) ois.readObject();
            inventory = (Map<String, Integer>) ois.readObject();
            ois.close();
            System.out.println("Data Loaded");
        } catch (Exception e) {
            System.out.println("No Previous Data Found, Starting Fresh");
        }
    }
}