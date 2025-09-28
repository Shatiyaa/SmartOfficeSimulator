import java.time.LocalTime;
import java.util.logging.Logger;

public class BlockRoomCommand implements Command {
    private int roomNum;
    private LocalTime start;
    private int duration;
    private OfficeConfig config;

    private static final Logger logger = Logger.getLogger(BlockRoomCommand.class.getName());

    public BlockRoomCommand(int roomNum, LocalTime start, int duration, OfficeConfig config) {
        this.roomNum = roomNum;
        this.start = start;
        this.duration = duration;
        this.config = config;
    }

    @Override
    public void execute() throws OfficeException {
        config.bookRoom(roomNum, start, duration);
        System.out.println("Room " + roomNum + " booked from " + start + " for " + duration + " minutes.");
        logger.info("Booked Room " + roomNum);
    }
}