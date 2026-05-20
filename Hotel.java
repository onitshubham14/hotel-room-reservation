public class Hotel {
    private Room[][] rooms;

    public Hotel() {
        rooms = new Room[3][5];
        initializeRooms();
    }

    public void initializeRooms() {
        for (int i = 0; i < 5; i++) {
            rooms[0][i] = new Room(101 + i, "Single", 1000, true);
        }
        for (int i = 0; i < 5; i++) {
            rooms[1][i] = new Room(201 + i, "Double", 1500, true);
        }
        for (int i = 0; i < 5; i++) {
            rooms[2][i] = new Room(301 + i, "Deluxe", 2500, true);
        }
    }

    public void displayAllRooms() {
        System.out.println("=================================");
        System.out.println("         ALL ROOMS");
        System.out.println("=================================");
        for (int i = 0; i < 3; i++) {
            System.out.println("--- Floor " + (i + 1) + " ---");
            for (int j = 0; j < 5; j++) {
                rooms[i][j].displayRoomDetails();
            }
        }
    }

    public void displayAvailableRooms() {
        System.out.println("=================================");
        System.out.println("       AVAILABLE ROOMS");
        System.out.println("=================================");
        boolean found = false;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                if (rooms[i][j].isAvailable()) {
                    rooms[i][j].displayRoomDetails();
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    public void bookRoom(int roomNumber) {
        Room room = getRoom(roomNumber);
        if (room == null) {
            System.out.println("Invalid room number: " + roomNumber);
            System.out.println("Valid rooms: 101-105 (Floor 1), 201-205 (Floor 2), 301-305 (Floor 3)");
            return;
        }
        if (room.isAvailable()) {
            room.setAvailable(false);
            System.out.println("Room " + roomNumber + " booked successfully.");
        } else {
            System.out.println("Room " + roomNumber + " is already occupied.");
        }
    }

    public void cancelBooking(int roomNumber) {
        Room room = getRoom(roomNumber);
        if (room == null) {
            System.out.println("Invalid room number: " + roomNumber);
            System.out.println("Valid rooms: 101-105 (Floor 1), 201-205 (Floor 2), 301-305 (Floor 3)");
            return;
        }
        if (!room.isAvailable()) {
            room.setAvailable(true);
            System.out.println("Booking for Room " + roomNumber + " cancelled successfully.");
        } else {
            System.out.println("Room " + roomNumber + " is already available. No booking to cancel.");
        }
    }

    public void searchRoom(int roomNumber) {
        Room room = getRoom(roomNumber);
        if (room == null) {
            System.out.println("Invalid room number: " + roomNumber);
            System.out.println("Valid rooms: 101-105 (Floor 1), 201-205 (Floor 2), 301-305 (Floor 3)");
            return;
        }
        System.out.println("=================================");
        System.out.println("       ROOM DETAILS");
        System.out.println("=================================");
        room.displayRoomDetails();
    }

    public Room getRoom(int roomNumber) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                if (rooms[i][j].getRoomNumber() == roomNumber) {
                    return rooms[i][j];
                }
            }
        }
        return null;
    }

    public int countAvailableRooms() {
        int count = 0;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 5; j++)
                if (rooms[i][j].isAvailable()) count++;
        return count;
    }

    public int countOccupiedRooms() {
        return getTotalRooms() - countAvailableRooms();
    }

    public int getTotalRooms() {
        return 15;
    }
}
