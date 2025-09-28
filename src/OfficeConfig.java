import java.time.LocalTime;
import java.util.*;
import java.util.logging.Logger;

public class OfficeConfig {
    private static OfficeConfig instance;
    private List<Room> rooms;
    private static final Logger logger = Logger.getLogger(OfficeConfig.class.getName());

    private OfficeConfig() {
        rooms = new ArrayList<>();
        logger.info("OfficeConfig initialized (Singleton)");
    }

    public static OfficeConfig getInstance() {
        if (instance == null) {
            synchronized (OfficeConfig.class) {
                if (instance == null) {
                    instance = new OfficeConfig();
                }
            }
        }
        return instance;
    }

    public void setRoomCount(int count) {
        rooms.clear();
        for (int i = 1; i <= count; i++) {
            rooms.add(new Room(i, 10)); // Default capacity 10
            // Register observers
            rooms.get(i - 1).registerObserver(new AcControl());
            rooms.get(i - 1).registerObserver(new LightsControl());
        }
    }

    public void setMaxCapacity(int roomNum, int capacity) throws OfficeException {
        if (roomNum < 1 || roomNum > rooms.size()) throw new OfficeException("Invalid room number. Please enter a valid room number.");
        rooms.get(roomNum - 1).setMaxCapacity(capacity); // Direct set for simplicity
        logger.info("Capacity set for Room " + roomNum);
    }

    public void addOccupants(int roomNum, int num) throws OfficeException {
        if (roomNum < 1 || roomNum > rooms.size()) throw new OfficeException("Room " + roomNum + " does not exist.");
        if (num == 1) throw new OfficeException("Room " + roomNum + " occupancy insufficient to mark as occupied.");
        rooms.get(roomNum - 1).addOccupant(num);
    }

    public void bookRoom(int roomNum, LocalTime start, int duration) throws OfficeException {
        if (roomNum < 1 || roomNum > rooms.size()) throw new OfficeException("Invalid room number. Please enter a valid room number.");
        Room room = rooms.get(roomNum - 1);
        room.checkAutoRelease();
        room.bookRoom(start, duration);
    }

    public void cancelBooking(int roomNum) throws OfficeException {
        if (roomNum < 1 || roomNum > rooms.size()) throw new OfficeException("Room " + roomNum + " does not exist.");
        Room room = rooms.get(roomNum - 1);
        if (room.getBookingStart() == null) throw new OfficeException("Room " + roomNum + " is not booked. Cannot cancel booking.");
        room.cancelBooking();
    }

    public String getRoomStatus(int roomNum) throws OfficeException {
        if (roomNum < 1 || roomNum > rooms.size()) throw new OfficeException("Room " + roomNum + " does not exist.");
        Room room = rooms.get(roomNum - 1);
        room.checkAutoRelease();
        if (room.getCurrentOccupants() == 0 && room.getBookingStart() != null) {
            System.out.println("Room " + roomNum + " is now unoccupied. Booking released. AC and lights off.");
        }
        return room.getStatus();
    }

    public void viewUsageStats() {
        int totalOccupied = 0;
        for (Room r : rooms) {
            totalOccupied += r.getCurrentOccupants();
        }
        System.out.println("Usage Stats: Total rooms: " + rooms.size() + ", Total occupants: " + totalOccupied);
        logger.info("Stats: " + totalOccupied + " occupants");
    }

    public List<Room> getRooms() { return Collections.unmodifiableList(rooms); }
}