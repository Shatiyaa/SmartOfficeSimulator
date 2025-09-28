import java.util.logging.Logger;

public class ConfigRoomCountCommand implements Command {
    private int count;
    private OfficeConfig config;

    private static final Logger logger = Logger.getLogger(ConfigRoomCountCommand.class.getName());

    public ConfigRoomCountCommand(int count, OfficeConfig config) {
        if (count <= 0) throw new IllegalArgumentException("Room count must be positive");
        this.count = count;
        this.config = config;
    }

    @Override
    public void execute() throws OfficeException {
        config.setRoomCount(count);
        System.out.println("Office configured with " + count + " meeting rooms: Room 1 to Room " + count + ".");
        logger.info("Configured " + count + " rooms");
    }
}