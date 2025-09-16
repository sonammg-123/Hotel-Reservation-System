package HotelReservationSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Reservation {
    private static int counter = 1;
    private int reservationId;
    private String guestName;
    private int roomNumber;
    private String contactNumber;

    public Reservation(String guestName, int roomNumber, String contactNumber) {
        this.reservationId = counter++;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.contactNumber = contactNumber;
    }

    public int getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Guest: %s | Room: %d | Contact: %s",
                reservationId, guestName, roomNumber, contactNumber);
    }
}

public class code1 {
    private static final List<Reservation> reservations = new ArrayList<>();

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nHOTEL MANAGEMENT SYSTEM");
            System.out.println("1. Reserve a room");
            System.out.println("2. View Reservations");
            System.out.println("3. Get Room Number");
            System.out.println("4. Update Reservation");
            System.out.println("5. Delete Reservation");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> reserveRoom(scanner);
                case 2 -> viewReservations();
                case 3 -> getRoomNumber(scanner);
                case 4 -> updateReservation(scanner);
                case 5 -> deleteReservation(scanner);
                case 0 -> {
                    exit();
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void reserveRoom(Scanner scanner) {
        System.out.print("Enter guest name: ");
        String guestName = scanner.nextLine();
        System.out.print("Enter room number: ");
        int roomNumber = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter contact number: ");
        String contactNumber = scanner.nextLine();

        Reservation reservation = new Reservation(guestName, roomNumber, contactNumber);
        reservations.add(reservation);
        System.out.println("Reservation successful! ID: " + reservation.getReservationId());
    }

    private static void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            System.out.println("\nCurrent Reservations:");
            for (Reservation r : reservations) {
                System.out.println(r);
            }
        }
    }

    private static void getRoomNumber(Scanner scanner) {
        System.out.print("Enter reservation ID: ");
        int reservationId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter guest name: ");
        String guestName = scanner.nextLine();

        for (Reservation r : reservations) {
            if (r.getReservationId() == reservationId && r.getGuestName().equalsIgnoreCase(guestName)) {
                System.out.println("Room number: " + r.getRoomNumber());
                return;
            }
        }
        System.out.println("Reservation not found.");
    }

    private static void updateReservation(Scanner scanner) {
        System.out.print("Enter reservation ID to update: ");
        int reservationId = scanner.nextInt();
        scanner.nextLine();

        for (Reservation r : reservations) {
            if (r.getReservationId() == reservationId) {
                System.out.print("Enter new guest name: ");
                String newGuestName = scanner.nextLine();
                System.out.print("Enter new room number: ");
                int newRoomNumber = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter new contact number: ");
                String newContactNumber = scanner.nextLine();

                r.setGuestName(newGuestName);
                r.setRoomNumber(newRoomNumber);
                r.setContactNumber(newContactNumber);

                System.out.println("Reservation updated successfully!");
                return;
            }
        }
        System.out.println("Reservation not found.");
    }

    private static void deleteReservation(Scanner scanner) {
        System.out.print("Enter reservation ID to delete: ");
        int reservationId = scanner.nextInt();

        for (Reservation r : reservations) {
            if (r.getReservationId() == reservationId) {
                reservations.remove(r);
                System.out.println("Reservation deleted successfully!");
                return;
            }
        }
        System.out.println("Reservation not found.");
    }

    public static void exit() throws InterruptedException {
        System.out.print("Exiting System");
        for (int i = 0; i < 5; i++) {
            System.out.print(".");
            Thread.sleep(500);
        }
        System.out.println("\nThank you for using Hotel Reservation System!");
    }
}
