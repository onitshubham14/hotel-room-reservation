import java.util.Scanner;

public class HotelReservationSystem {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        BillingService billing = new BillingService();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println(" HOTEL ROOM RESERVATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Display All Rooms");
            System.out.println("2. Display Available Rooms");
            System.out.println("3. Book Room");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Search Room");
            System.out.println("6. Calculate Bill");
            System.out.println("7. Hotel Statistics");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                choice = 0;
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    hotel.displayAllRooms();
                    break;

                case 2:
                    hotel.displayAvailableRooms();
                    break;

                case 3:
                    System.out.print("Enter room number to book: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid room number.");
                        scanner.next();
                        break;
                    }
                    int bookRoomNo = scanner.nextInt();
                    if (hotel.getRoom(bookRoomNo) == null) {
                        System.out.println("Invalid room number: " + bookRoomNo);
                    } else {
                        hotel.bookRoom(bookRoomNo);
                    }
                    break;

                case 4:
                    System.out.print("Enter room number to cancel booking: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid room number.");
                        scanner.next();
                        break;
                    }
                    int cancelRoomNo = scanner.nextInt();
                    if (hotel.getRoom(cancelRoomNo) == null) {
                        System.out.println("Invalid room number: " + cancelRoomNo);
                    } else {
                        hotel.cancelBooking(cancelRoomNo);
                    }
                    break;

                case 5:
                    System.out.print("Enter room number to search: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid room number.");
                        scanner.next();
                        break;
                    }
                    int searchRoomNo = scanner.nextInt();
                    hotel.searchRoom(searchRoomNo);
                    break;

                case 6:
                    System.out.print("Enter room number: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid room number.");
                        scanner.next();
                        break;
                    }
                    int billRoomNo = scanner.nextInt();
                    Room room = hotel.getRoom(billRoomNo);
                    if (room == null) {
                        System.out.println("Invalid room number: " + billRoomNo);
                        break;
                    }
                    System.out.print("Enter number of days stayed: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid input for days.");
                        scanner.next();
                        break;
                    }
                    int days = scanner.nextInt();
                    if (days <= 0) {
                        System.out.println("Days must be greater than 0.");
                        break;
                    }
                    billing.generateBill(room.getRoomNumber(), room.getRoomType(), days, room.getPricePerDay());
                    break;

                case 7:
                    int total = hotel.getTotalRooms();
                    int available = hotel.countAvailableRooms();
                    int occupied = hotel.countOccupiedRooms();
                    double occupancyPercent = ((double) occupied / total) * 100;
                    System.out.println("=================================");
                    System.out.println("       HOTEL STATISTICS");
                    System.out.println("=================================");
                    System.out.println("Total Rooms       : " + total);
                    System.out.println("Available Rooms   : " + available);
                    System.out.println("Occupied Rooms    : " + occupied);
                    System.out.printf("Occupancy %%       : %.2f%%%n", occupancyPercent);
                    System.out.println("=================================");
                    break;

                case 8:
                    System.out.println("Thank you for using Hotel Reservation System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 8.");
            }

        } while (choice != 8);

        scanner.close();
    }
}
