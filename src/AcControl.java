import java.util.logging.Logger;

public class AcControl implements Observer {
    private static final Logger logger = Logger.getLogger(AcControl.class.getName());

    @Override
    public void update(String message) {
        System.out.println("AC Control: " + message);
        logger.info("AC updated: " + message);
    }
}