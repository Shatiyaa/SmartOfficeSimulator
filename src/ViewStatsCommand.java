import java.util.logging.Logger;

public class ViewStatsCommand implements Command {
    private OfficeConfig config;

    private static final Logger logger = Logger.getLogger(ViewStatsCommand.class.getName());

    public ViewStatsCommand(OfficeConfig config) {
        this.config = config;
    }

    @Override
    public void execute() throws OfficeException {
        config.viewUsageStats();
        logger.info("Usage stats viewed");
    }
}