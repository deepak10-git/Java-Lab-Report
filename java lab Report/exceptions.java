
import java.util.Scanner;

// Custom Exception
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Reservation class
class Reservation {

    boolean seats[] = new boolean[6];

    // Method to reserve seats
    void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {

        // Check invalid seat number
        if (seatNumber < 1 || seatNumber > 5) {
            throw new IllegalArgumentException(
                "Invalid seat number! Choose between 1 and 5."
            );
        }

        // Check whether seat is already booked
        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException(
                "Seat " + seatNumber + " is already booked!"
            );
        }

        // Reserve the seat
        seats[seatNumber] = true;

        System.out.println(
            "Seat " + seatNumber + " reserved successfully!"
        );
    }
}

// Main class
public class exceptions {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.println("RAILWAY RESERVATION SYSTEM");
            System.out.println("Available seats: 1 to 5");

            System.out.print("Enter seat number to reserve: ");

            int seat = sc.nextInt();

            r.reserveSeat(seat);

        }
        catch (SeatAlreadyBookedException e) {
            System.out.println("Booking Error: " + e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println("Invalid Seat: " + e.getMessage());
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer!");
        }
        finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}
