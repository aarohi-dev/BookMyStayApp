import java.util.*;

class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}

class RoomInventory {
    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single", 2);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrement(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }

    public void displayInventory() {
        System.out.println("Current Inventory:");
        for (String key : inventory.keySet()) {
            System.out.println(key + " : " + inventory.get(key));
        }
        System.out.println();
    }
}

class BookingService {
    private Queue<Reservation> requestQueue;
    private RoomInventory inventory;
    private HashMap<String, Set<String>> allocatedRooms;
    private int roomCounter = 1;

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
        requestQueue = new LinkedList<>();
        allocatedRooms = new HashMap<>();
    }

    public void addRequest(Reservation r) {
        requestQueue.add(r);
    }

    public void processBookings() {
        while (!requestQueue.isEmpty()) {
            Reservation r = requestQueue.poll();
            String type = r.getRoomType();

            if (inventory.getAvailability(type) > 0) {
                String roomId = type.substring(0, 1).toUpperCase() + roomCounter++;
                allocatedRooms.putIfAbsent(type, new HashSet<>());
                allocatedRooms.get(type).add(roomId);
                inventory.decrement(type);
                System.out.println("Reservation confirmed for " + r.getGuestName() + " -> Room ID: " + roomId);
            } else {
                System.out.println("Reservation failed for " + r.getGuestName() + " (No " + type + " rooms available)");
            }
        }
    }

    public void displayAllocations() {
        System.out.println("\nAllocated Rooms:");
        for (String type : allocatedRooms.keySet()) {
            System.out.println(type + " : " + allocatedRooms.get(type));
        }
    }
}

public class UseCase6RoomAllocationService {
    public static void main(String[] args) {
        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        service.addRequest(new Reservation("Alice", "Single"));
        service.addRequest(new Reservation("Bob", "Double"));
        service.addRequest(new Reservation("Charlie", "Suite"));
        service.addRequest(new Reservation("David", "Single"));

        inventory.displayInventory();

        service.processBookings();

        inventory.displayInventory();

        service.displayAllocations();
    }
}