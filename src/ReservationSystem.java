import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ReservationSystem {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java ReservationSystem <ReservationFile> <UserFile>");
            System.exit(1);
        }

        String reservationFile = args[0];
        String userFile = args[1];

        Map<String, User> userId = new HashMap<>();
        Map<String, String> seatToUserId = new HashMap<>();

        boolean createdReservationFile = checkFileExistsAndCreate(reservationFile);
        boolean createdUserFile = checkFileExistsAndCreate(userFile);

        if (createdReservationFile && createdUserFile) {
            System.out.println(createdReservationFile + " and " + createdUserFile + " are now created.");
        } else if (createdReservationFile || createdUserFile) {
            System.out.println("Created missing file(s).");
        } else {
            System.out.println("Existing reservations and users are loaded.");
        }
    }

    // return true if new file is created, false if the file already exists
    private static boolean checkFileExistsAndCreate(String fileName) {
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                return file.createNewFile();
            }
            return false;
        } catch (IOException e) {
            System.out.println("Error creating/checking file: " + fileName);
            return false;
        }
    }
}
