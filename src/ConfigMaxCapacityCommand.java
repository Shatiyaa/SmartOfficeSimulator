import java.util.logging.Logger;

public class ConfigMaxCapacityCommand implements Command {
    private int roomNum;
    private int capacity;
    private OfficeConfig config;

    private static final Logger logger = Logger.getLogger(ConfigMaxCapacityCommand.class.getName());

    public ConfigMaxCapacityCommand(int roomNum, int capacity, OfficeConfig config) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        this.roomNum = roomNum;
        this.capacity = capacity;
        this.config = config;
    }

    @Override
    public void execute() throws OfficeException {
        config.setMaxCapacity(roomNum, capacity);
        System.out.println("Room " + roomNum + " maximum capacity set to " + capacity + ".");
        logger.info("Set capacity for Room " + roomNum + " to " + capacity);
    }
}