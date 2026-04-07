import java.util.*;

class UseCase10BookingCancellation {
    static Map<String, String> bookings = new HashMap<>();
    static Map<String, Integer> inventory = new HashMap<>();
    static Stack<String> rollbackStack = new Stack<>();
    static Set<String> cancelledBookings = new HashSet<>();

    public static void main(String[] args) {
        inventory.put("Single", 2);
        inventory.put("Double", 2);

        bookRoom("B101", "Single", "R1");
        bookRoom("B102", "Double", "R2");

        cancelBooking("B101");
        cancelBooking("B200");
        cancelBooking("B101");

        System.out.println("Final Inventory: " + inventory);
    }

    static void bookRoom(String bookingId, String roomType, String roomId) {
        if (inventory.get(roomType) > 0) {
            bookings.put(bookingId, roomType + ":" + roomId);
            inventory.put(roomType, inventory.get(roomType) - 1);
            System.out.println("Booked " + bookingId + " -> " + roomId);
        } else {
            System.out.println("No rooms available for " + roomType);
        }
    }

    static void cancelBooking(String bookingId) {
        if (!bookings.containsKey(bookingId)) {
            System.out.println("Invalid booking ID: " + bookingId);
            return;
        }

        if (cancelledBookings.contains(bookingId)) {
            System.out.println("Already cancelled: " + bookingId);
            return;
        }

        String data = bookings.get(bookingId);
        String[] parts = data.split(":");
        String roomType = parts[0];
        String roomId = parts[1];

        rollbackStack.push(roomId);

        inventory.put(roomType, inventory.get(roomType) + 1);

        cancelledBookings.add(bookingId);

        System.out.println("Cancelled " + bookingId + ", Room Released: " + rollbackStack.pop());
    }
}