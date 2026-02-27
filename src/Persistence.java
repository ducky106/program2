import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Persistence {
    public static Map<String, User> loadUsers(String fileName) {
        Map<String, User> users = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] data = line.split("\\|");
                if (data.length < 3) continue;

                String userId = data[0].trim();
                String password = data[1].trim();
                String name = data[2].trim();

                users.put(userId, new User(userId, password, name));
            }
        } catch (IOException e) {
            System.out.println("Error loading users from " + fileName);
        }
        return users;
    }

    public static void saveUsers(String file, Map<String, User> users) {
        try (PrintWriter printWriter = new PrintWriter(new FileWriter(file, false))) {
            for (Map.Entry<String, User> entry : users.entrySet()) {
                printWriter.println(entry.getKey() + "|" +
                        entry.getValue().getPassword() + "|" +
                        entry.getValue().getName());
            }
        } catch (IOException e) {
            System.out.println("Error saving users to " + file);
        }
    }

    public static Map<String, String> loadReservations(String fileName) {
        Map<String, String> seatToUserId = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] data = line.split("\\|");
                if (data.length < 2) continue;

                String seatId = data[0].trim().toUpperCase();
                String userId = data[1].trim();

                if (!userId.isEmpty()) {
                    seatToUserId.put(seatId, userId);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return seatToUserId;
    }

    public static void saveReservations(String file, Map<String, String> seatToUserId) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file, false))) {
            for (Map.Entry<String, String> entry : seatToUserId.entrySet()) {
                pw.println(entry.getKey() + "|" + entry.getValue());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } ;
    }
}
