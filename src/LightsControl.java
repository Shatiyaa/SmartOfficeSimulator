import java.util.logging.Logger;

public class LightsControl implements Observer {
    private static final Logger logger = Logger.getLogger(LightsControl.class.getName());

    @Override
    public void update(String message) {
        System.out.println("Lights Control: " + message);
        logger.info("Lights updated: " + message);
    }
}