import java.util.logging.Logger;

public class CancelRoomCommand implements Command {
    private int roomNum;
    private OfficeConfig config;

    private static final Logger logger = Logger.getLogger(CancelRoomCommand.class.getName());

    public CancelRoomCommand(int roomNum, OfficeConfig config) {
        this.roomNum = roomNum;
        this.config = config;
    }

    @Override
    public void execute() throws OfficeException {
        config.cancelBooking(roomNum);
        System.out.println("Booking for Room " + roomNum + " cancelled successfully.");
        logger.info("Cancelled Room " + roomNum);
    }
}