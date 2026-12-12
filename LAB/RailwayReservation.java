import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {
    boolean seats[] = new boolean[5];

    void reserveSeat(int seat) throws SeatAlreadyBookedException {
        if (seat < 1 || seat > 5) {
            throw new IllegalArgumentException();
        }

        if (seats[seat - 1]) {
            throw new SeatAlreadyBookedException("Seat already booked!");
        }

        seats[seat - 1] = true;
        System.out.println("Ticket booked successfully!");
    }
}

public class RailwayReservation {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();
        String choice = "yes";

        while (choice.equalsIgnoreCase("yes")) {
            boolean booked = false;

            try {
                System.out.print("\nEnter passenger name: ");
                String name = sc.nextLine();
                System.out.println("Passenger: " + name);

                while (true) {
                    System.out.print("Enter seat number (1-5): ");
                    int seat = sc.nextInt();
                    sc.nextLine();

                    try {
                        r.reserveSeat(seat);
                        booked = true;
                        break;
                    } catch (SeatAlreadyBookedException e) {
                        System.out.println(e.getMessage());
                        System.out.println("Please choose another seat.");
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid seat number!");
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
            } finally {
                if (booked) {
                    System.out.println("Transaction completed successfully.");
                } else {
                    System.out.println("Transaction could not be completed.");
                }
            }

            do {
                System.out.print("\nBook another ticket? (yes/no): ");
                choice = sc.nextLine();

                if (!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("no")) {
                    System.out.println("Invalid choice! Please enter yes or no.");
                }
            } while (!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("no"));
        }

        System.out.println("\nThank you for using Railway Reservation System!");
        sc.close();
        System.out.println("Bharath U\n1WN52CS051");
    }
}
