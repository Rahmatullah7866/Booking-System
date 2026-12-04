package BookingSystem;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        SeatBooking bookingManager = new SeatBooking();

        while (true) {
            System.out.println("\n1. Add Booking\n2. Cancel Booking\n3. Update Booking\n4. Display Booking\n5. Exit");
            System.out.println("Choose an options: ");

            int choice = -1;
            try {
                choice = keyboard.nextInt();
                keyboard.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                keyboard.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Enter Seat Number: ");
                    String seatNumber = keyboard.next();
                    bookingManager.addNewBooking(seatNumber);
                    break;
                case 2:
                    System.out.println("Enter Seat Number to cancel: ");
                    String seatNumberToCancel = keyboard.next();
                    bookingManager.cancelBooking(seatNumberToCancel);
                    break;
                case 3:
                    System.out.println("Enter Seat Number to update: ");
                    String oldSeatNumber = keyboard.next();
                    System.out.println("Enter new Seat Number: ");
                    String newSeatNumber = keyboard.next();
                    bookingManager.updateBooking(oldSeatNumber,newSeatNumber);
                    break;
                case 4:
                    bookingManager.displayBookings();
                    break;
                case 5:
                    System.out.println("Exiting program.");
                    keyboard.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again");
                    break;
            }
        }
    }
}
