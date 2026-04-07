import java.util.*;

class UseCase11ConcurrentBookingSimulation {
    static Map<String, Integer> inventory = new HashMap<>();
    static Queue<String> bookingQueue = new LinkedList<>();

    public static void main(String[] args) {
        inventory.put("Single", 2);

        bookingQueue.add("Guest1");
        bookingQueue.add("Guest2");
        bookingQueue.add("Guest3");
        bookingQueue.add("Guest4");

        Thread t1 = new Thread(new BookingProcessor(), "Thread-1");
        Thread t2 = new Thread(new BookingProcessor(), "Thread-2");

        t1.start();
        t2.start();
    }

    static class BookingProcessor implements Runnable {
        public void run() {
            while (true) {
                String guest;
                synchronized (bookingQueue) {
                    if (bookingQueue.isEmpty()) break;
                    guest = bookingQueue.poll();
                }
                processBooking(guest);
            }
        }

        void processBooking(String guest) {
            synchronized (inventory) {
                int available = inventory.get("Single");
                if (available > 0) {
                    inventory.put("Single", available - 1);
                    System.out.println(Thread.currentThread().getName() + " booked room for " + guest);
                } else {
                    System.out.println(Thread.currentThread().getName() + " failed for " + guest + " (No rooms)");
                }
            }
        }
    }
}