import java.util.*;

class Customer {
    String name;
    String phone;
    int days;

    Customer(String name, String phone, int days) {
        this.name = name;
        this.phone = phone;
        this.days = days;
    }

    @Override
    public String toString() {
        return "Customer: " + name + ", Phone: " + phone + ", Days: " + days;
    }
}

class Room {
    int roomNumber;
    String type; // Single, Double, Suite
    boolean isAC;
    boolean isBooked;
    Customer customer; // store customer if booked

    Room(int roomNumber, String type, boolean isAC) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isAC = isAC;
        this.isBooked = false;
        this.customer = null;
    }

    void bookRoom(Customer cust) {
        if (!isBooked) {
            isBooked = true;
            this.customer = cust;
            System.out.println("✅ Room " + roomNumber + " booked successfully for " + cust.name);
        } else {
            System.out.println("❌ Room " + roomNumber + " is already booked!");
        }
    }

    void freeRoom() {
        if (isBooked) {
            System.out.println("✅ Room " + roomNumber + " is now free. Customer " + customer.name + " checked out.");
            isBooked = false;
            customer = null;
        } else {
            System.out.println("❌ Room " + roomNumber + " is already free!");
        }
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " (" + type + ", " + (isAC ? "AC" : "Non-AC") + ") - "
                + (isBooked ? "Booked by " + customer.name : "Available");
    }
}

public class HotelReservationSystem {
    private static Scanner sc = new Scanner(System.in);
    private static List<Room> rooms = new ArrayList<>();

    // Initialize hotel with default rooms
    private static void initializeRooms() {
        rooms.add(new Room(101, "Single", true));
        rooms.add(new Room(102, "Single", false));
        rooms.add(new Room(201, "Double", true));
        rooms.add(new Room(202, "Double", false));
        rooms.add(new Room(301, "Suite", true));
        rooms.add(new Room(302, "Suite", false));
    }

    private static void viewAvailableRooms() {
        System.out.println("\n=== Available Rooms ===");
        boolean found = false;
        for (Room room : rooms) {
            if (!room.isBooked) {
                System.out.println(room);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available rooms at the moment.");
        }
    }

    private static void bookRoom() {
        viewAvailableRooms();
        System.out.print("\nEnter Room Number to book: ");
        int roomNo = sc.nextInt();
        sc.nextLine(); // clear buffer

        for (Room room : rooms) {
            if (room.roomNumber == roomNo) {
                if (!room.isBooked) {
                    // Get customer details
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Days of Stay: ");
                    int days = sc.nextInt();

                    Customer cust = new Customer(name, phone, days);
                    room.bookRoom(cust);
                } else {
                    System.out.println("❌ Room already booked!");
                }
                return;
            }
        }
        System.out.println("❌ Room not found!");
    }

    private static void checkoutRoom() {
        System.out.print("\nEnter Room Number to check out: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {
            if (room.roomNumber == roomNo) {
                room.freeRoom();
                return;
            }
        }
        System.out.println("❌ Room not found!");
    }

    private static void viewAllRooms() {
        System.out.println("\n=== All Rooms ===");
        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    private static void viewBookings() {
        System.out.println("\n=== Current Bookings ===");
        boolean found = false;
        for (Room room : rooms) {
            if (room.isBooked && room.customer != null) {
                System.out.println(room + " → " + room.customer);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No bookings yet.");
        }
    }

    public static void main(String[] args) {
        initializeRooms();
        int choice;

        do {
            System.out.println("\n=== Hotel Reservation System ===");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Rooms");
            System.out.println("4. View Current Bookings (with Customer Details)");
            System.out.println("5. Check-Out a Room");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> viewAvailableRooms();
                case 2 -> bookRoom();
                case 3 -> viewAllRooms();
                case 4 -> viewBookings();
                case 5 -> checkoutRoom();
                case 6 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);
    }
}
