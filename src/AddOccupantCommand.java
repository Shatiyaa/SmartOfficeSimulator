import java.util.logging.Logger;

public class AddOccupantCommand implements Command {
    private int roomNum;
    private int numOccupants;
    private OfficeConfig config;

    private static final Logger logger = Logger.getLogger(AddOccupantCommand.class.getName());

    public AddOccupantCommand(int roomNum, int numOccupants, OfficeConfig config) {
        this.roomNum = roomNum;
        this.numOccupants = numOccupants;
        this.config = config;
    }

    @Override
    public void execute() throws OfficeException {
        config.addOccupants(roomNum, numOccupants);
    }
}