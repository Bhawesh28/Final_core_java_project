
import java.util.ArrayList;
import java.util.Scanner;

public class HotelManagement {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        rooms.add(new Room(101, "Single", 2000));
        rooms.add(new Room(102, "Double", 3500));
        rooms.add(new Room(103, "Suite", 5000));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    public static void viewAvailableRooms() {
        for (Room room : rooms) {
            if (!room.isBooked()) {
                System.out.println(room);
            }
        }
    }

    public static void bookRoom() {
        System.out.print("Enter Room Number to Book: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNo && !room.isBooked()) {

                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                room.bookRoom();
                bookings.add(new Booking(name, roomNo));

                System.out.println("Room Booked Successfully!");
                return;
            }
        }
        System.out.println("Room not available!");
    }

    public static void cancelBooking() {
        System.out.print("Enter Room Number to Cancel: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNo && room.isBooked()) {

                room.cancelBooking();
                bookings.removeIf(b -> b.getRoomNumber() == roomNo);

                System.out.println("Booking Cancelled!");
                return;
            }
        }
        System.out.println("Booking not found!");
    }

    public static void viewBookings() {
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }
}
