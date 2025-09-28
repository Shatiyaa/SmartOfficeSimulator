import java.time.LocalTime;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.io.IOException;

public class OfficeMain {
    private static final Logger logger = Logger.getLogger(OfficeMain.class.getName());

    public static void main(String[] args) {
        try {
            FileHandler fileHandler = new FileHandler("office.log", true);
            fileHandler.setLevel(Level.ALL);
            logger.addHandler(fileHandler);
            logger.setLevel(Level.ALL);
        } catch (IOException e) {
            System.err.println("Logging setup failed: " + e.getMessage());
        }

        OfficeConfig config = OfficeConfig.getInstance();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        do {
            System.out.println("\nSmart Office Menu:");
            System.out.println("1. Config Room Count (e.g., 3)");
            System.out.println("2. Config Room Max Capacity (room num, capacity e.g., 1 10)");
            System.out.println("3. Add Occupant (room num, num e.g., 1 2)");
            System.out.println("4. Block Room (room num, HH:mm, mins e.g., 1 09:00 60)");
            System.out.println("5. Cancel Room (room num e.g., 1)");
            System.out.println("6. Room Status (room num e.g., 1)");
            System.out.println("7. View Usage Stats");
            System.out.println("8. Quit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Room count: ");
                        int count = Integer.parseInt(scanner.nextLine().trim());
                        new ConfigRoomCountCommand(count, config).execute();
                        break;
                    case "2":
                        System.out.print("Room num: ");
                        int room = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Capacity: ");
                        int cap = Integer.parseInt(scanner.nextLine().trim());
                        new ConfigMaxCapacityCommand(room, cap, config).execute();
                        break;
                    case "3":
                        System.out.print("Room num: ");
                        int rAdd = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Num occupants: ");
                        int numAdd = Integer.parseInt(scanner.nextLine().trim());
                        new AddOccupantCommand(rAdd, numAdd, config).execute();
                        break;
                    case "4":
                        System.out.print("Room num: ");
                        int rBlock = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Start (HH:mm): ");
                        LocalTime start = LocalTime.parse(scanner.nextLine().trim());
                        System.out.print("Duration mins: ");
                        int dur = Integer.parseInt(scanner.nextLine().trim());
                        new BlockRoomCommand(rBlock, start, dur, config).execute();
                        break;
                    case "5":
                        System.out.print("Room num: ");
                        int rCancel = Integer.parseInt(scanner.nextLine().trim());
                        new CancelRoomCommand(rCancel, config).execute();
                        break;
                    case "6":
                        System.out.print("Room num: ");
                        int rStatus = Integer.parseInt(scanner.nextLine().trim());
                        new RoomStatusCommand(rStatus, config).execute();
                        break;
                    case "7":
                        new ViewStatsCommand(config).execute();
                        break;
                    case "8":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                        logger.warning("Invalid menu choice: " + choice);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number input. Retry.");
                logger.warning("Number format error: " + e.getMessage());
            } catch (OfficeException e) {
                System.out.println("Error: " + e.getMessage());
                logger.severe("Office error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage() + ". Retry.");
                logger.severe("Unexpected: " + e.getMessage());
            }
        } while (running);

        scanner.close();
        logger.info("App exited.");
    }
}