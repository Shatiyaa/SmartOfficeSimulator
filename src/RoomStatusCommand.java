import java.util.logging.Logger;

public class RoomStatusCommand implements Command {
    private int roomNum;
    private OfficeConfig config;

    private static final Logger logger = Logger.getLogger(RoomStatusCommand.class.getName());

    public RoomStatusCommand(int roomNum, OfficeConfig config) {
        this.roomNum = roomNum;
        this.config = config;
    }

    @Override
    public void execute() throws OfficeException {
        System.out.println(config.getRoomStatus(roomNum));
        logger.info("Status for Room " + roomNum);
    }
}