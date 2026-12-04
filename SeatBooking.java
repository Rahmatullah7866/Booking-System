package BookingSystem;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SeatBooking {
    private List<Seat> bookedSeatsList;

    public SeatBooking() {
        this.bookedSeatsList = new ArrayList<>();
    }

    //method to add a new seat booking
    public void addNewBooking(String seatNumber) {
        for (Seat seat : bookedSeatsList) {
            if (seat.getSeatNumber().equals(seatNumber) && seat.isBooked() && !seat.isCanceled()) {
                System.out.println("Seat: " + seatNumber + " is already booked");
            }
        }

        Seat newSeat = new Seat(seatNumber);
        newSeat.setBooked(true);
        newSeat.setBookingDate(new Date());
        bookedSeatsList.add(newSeat);
        System.out.println("Seat Number: " + seatNumber + " has been successfully booked");
    }

    // method to cancel a booking
    public void cancelBooking(String seatNumber) {
        for (Seat seat : bookedSeatsList) {
            if (seat.getSeatNumber().equals(seatNumber) && !seat.isCanceled()) {
                seat.setCanceled(true);
                seat.setBooked(false);
                System.out.println("Booking for seat " + seat.getSeatNumber() + " has been successfully canceled");
                return;
            }
        }
        System.out.println("No booking found for seat Number: " + seatNumber);

    }

    // method to update a booking seat number
    public void updateBooking(String oldSeatNumber, String newSeatNumber) {
        for (Seat seat : bookedSeatsList) {
            if (seat.getSeatNumber().equals(oldSeatNumber) && !seat.isCanceled()) {
                seat.setSeatNumber(newSeatNumber);
                System.out.println("Seat " + oldSeatNumber + " has been updated to " + newSeatNumber);
                return;
            }
        }
        System.out.println("Seat " + oldSeatNumber + " not found");
    }

    // method to display all booking
    public void displayBookings() {
        if (bookedSeatsList.isEmpty()) {
            System.out.println("No bookings made yet.");
        } else {
            for (Seat seat : bookedSeatsList) {
                if (!seat.isCanceled() && seat.isBooked()) {
                    System.out.println("Seat Number: " + seat.getSeatNumber() + ", Booking Date: " + seat.getBookingDate());
                }
            }
        }
    }
}
