import java.time.LocalTime;
import java.util.logging.Logger;
import java.util.*;

public class Room implements Subject {
    private int roomNumber;
    private int maxCapacity;
    private int currentOccupants;
    private LocalTime bookingStart;
    private int bookingDurationMinutes; // In minutes
    private boolean acOn;
    private boolean lightsOn;
    private List<Observer> observers = new ArrayList<>();

    private static final Logger logger = Logger.getLogger(Room.class.getName());
    private Random random = new Random();

    public Room(int roomNumber, int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Max capacity must be positive");
        }
        this.roomNumber = roomNumber;
        this.maxCapacity = maxCapacity;
        this.currentOccupants = 0;
        this.acOn = false;
        this.lightsOn = false;
        logger.info("Room " + roomNumber + " created with max capacity " + maxCapacity);
    }

    public void addOccupant(int num) throws OfficeException {
        if (num < 0) throw new OfficeException("Number of occupants cannot be negative");
        currentOccupants += num;
        if (currentOccupants >= 2) {
            setOccupied(true);
        }
        notifyObservers("Room " + roomNumber + " now occupied by " + currentOccupants + " persons. ");
        logger.info("Added " + num + " occupants to Room " + roomNumber);
        // Creative: Random event
        if (random.nextBoolean()) {
            System.out.println("Random Event: Unexpected visitor in Room " + roomNumber + "!");
        }
    }

    public void removeOccupant(int num) throws OfficeException {
        if (num < 0 || currentOccupants < num) throw new OfficeException("Invalid number of occupants to remove");
        currentOccupants -= num;
        if (currentOccupants < 2) {
            setOccupied(false);
        }
        notifyObservers("Room " + roomNumber + " now unoccupied. AC and lights turned off.");
        logger.info("Removed " + num + " occupants from Room " + roomNumber);
    }

    public void bookRoom(LocalTime start, int duration) throws OfficeException {
        if (isOccupied()) throw new OfficeException("Room " + roomNumber + " is occupied. Cannot book.");
        this.bookingStart = start;
        this.bookingDurationMinutes = duration;
        notifyObservers("Room " + roomNumber + " booked from " + start + " for " + duration + " minutes.");
        logger.info("Booked Room " + roomNumber + " from " + start + " for " + duration + " mins");
    }

    public void cancelBooking() throws OfficeException {
        if (bookingStart == null) throw new OfficeException("Room " + roomNumber + " is not booked. Cannot cancel.");
        bookingStart = null;
        bookingDurationMinutes = 0;
        notifyObservers("Booking for Room " + roomNumber + " cancelled successfully.");
        logger.info("Cancelled booking for Room " + roomNumber);
    }

    public void checkAutoRelease() {
        if (bookingStart != null && currentOccupants == 0) {
            LocalTime now = LocalTime.now(); // Simulate current time
            if (now.isAfter(bookingStart.plusMinutes(5))) {
                try {
                    cancelBooking();
                } catch (OfficeException e) {
                    logger.warning("Auto-release failed: " + e.getMessage());
                }
            }
        }
    }

    private void setOccupied(boolean occupied) {
        acOn = occupied;
        lightsOn = occupied;
        if (!occupied) {
            // Simulate delay for performance (non-blocking in real app)
            try {
                Thread.sleep(100); // 5-min simulation shortened
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public boolean isOccupied() { return currentOccupants >= 2; }
    public int getRoomNumber() { return roomNumber; }
    public int getCurrentOccupants() { return currentOccupants; }
    public int getMaxCapacity() { return maxCapacity; }
    public boolean isAcOn() { return acOn; }
    public boolean isLightsOn() { return lightsOn; }
    public LocalTime getBookingStart() { return bookingStart; }
    public int getBookingDuration() { return bookingDurationMinutes; }

    @Override
    public void registerObserver(Observer o) {
        if (o != null) observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer o : observers) {
            o.update(message + (acOn ? "AC and lights turned on." : "AC and lights turned off."));
        }
    }
// ...existing code...
public void setMaxCapacity(int capacity) {
    if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
    this.maxCapacity = capacity;
}
// ...existing code...
    public String getStatus() {
        return "Room " + roomNumber + ": Occupied=" + currentOccupants + "/" + maxCapacity + ", AC=" + acOn + ", Lights=" + lightsOn +
               (bookingStart != null ? ", Booked until " + bookingStart.plusMinutes(bookingDurationMinutes) : "");
    }
}