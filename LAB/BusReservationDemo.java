class BusReservation {
    private boolean isSeatBooked = false;

    // 1. WITHOUT synchronization (Causes Race Condition)
    public void bookSeatUnsafe(String customerName) {
        if (!isSeatBooked) {
            System.out.println(customerName + " checked availability: Seat is FREE.");
            try {
                // Simulates processing delay (payment/network), exposing the race condition
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            isSeatBooked = true;
            System.out.println("SUCCESS: " + customerName + " booked the seat!");
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", seat is already booked.");
        }
    }

    // 2. WITH synchronization (Thread-Safe)
    public synchronized void bookSeatSafe(String customerName) {
        if (!isSeatBooked) {
            System.out.println(customerName + " checked availability: Seat is FREE.");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            isSeatBooked = true;
            System.out.println("SUCCESS: " + customerName + " booked the seat!");
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", seat is already booked.");
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        // --- PART 1: Demonstrating Race Condition ---
        System.out.println("=== WITHOUT SYNCHRONIZATION (Race Condition) ===");
        BusReservation unsafeBus = new BusReservation();

        Thread c1 = new Thread(() -> unsafeBus.bookSeatUnsafe("Customer 1"));
        Thread c2 = new Thread(() -> unsafeBus.bookSeatUnsafe("Customer 2"));

        c1.start();
        c2.start();
        c1.join();
        c2.join();

        // --- PART 2: Demonstrating Thread-Safe Booking ---
        System.out.println("\n=== WITH SYNCHRONIZATION (Safe Access) ===");
        BusReservation safeBus = new BusReservation();

        Thread c3 = new Thread(() -> safeBus.bookSeatSafe("Customer 3"));
        Thread c4 = new Thread(() -> safeBus.bookSeatSafe("Customer 4"));

        c3.start();
        c4.start();
        c3.join();
        c4.join();
        System.out.println("Bharath U\n1WN52CS051");
    }
}
