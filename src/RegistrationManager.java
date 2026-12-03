import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class RegistrationManager {
    private static final String MEMBER_FILE = "members.csv";
    // Load member IDs and names from members.csv into parallel arrays.
    public static int loadMembers(int[] memberIDs, String[] memberNames) {
        File file = new File(MEMBER_FILE);
        if (!file.exists()) {
            System.out.println("members.csv not found. No saved members loaded.");
            return 0;
        }
        int count = 0;
        try (Scanner fileInput = new Scanner(file)) {
            while (fileInput.hasNextLine() && count < memberIDs.length && count < memberNames.length) {
                String line = fileInput.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (line.toLowerCase().startsWith("memberid,")) {
                    continue; // Support an optional header row
                }
                String[] data = line.split(",", 2);
                if (data.length < 2) {
                    continue;
                }
                try {
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    if (!name.isEmpty()) {
                        memberIDs[count] = id;
                        memberNames[count] = name;
                        count++;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid member record: " + line);
                }
            }
            System.out.println("Loaded " + count + " member account(s).");
        } catch (IOException e) {
            System.out.println("Could not read members.csv: " + e.getMessage());
        }
        return count;
    }
    // Register a member, save the record, and return the updated member count.
    public static int register(Scanner input, int[] memberIDs,
                               String[] memberNames, int memberCount) {
        System.out.println("\n========== NEW MEMBER REGISTRATION ==========");
        if (memberCount >= memberIDs.length || memberCount >= memberNames.length) {
            System.out.println("Member registration is full.");
            return memberCount;
        }
        System.out.print("Enter your full name: ");
        String name = input.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter your name: ");
            name = input.nextLine().trim();
        }
        // Keep the CSV simple: replace commas in names with spaces.
        name = name.replace(',', ' ');
        int newID = 1001;
        for (int i = 0; i < memberCount; i++) {
            if (memberIDs[i] >= newID) {
                newID = memberIDs[i] + 1;
            }
        }
        File file = new File(MEMBER_FILE);
        boolean needsHeader = !file.exists() || file.length() == 0;
        boolean needsLineBreak = false;
        if (file.exists() && file.length() > 0) {
            try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
                raf.seek(file.length() - 1);
                int lastCharacter = raf.read();
                needsLineBreak = lastCharacter != '\n' && lastCharacter != '\r';
            } catch (IOException e) {
                System.out.println("Could not check members.csv: " + e.getMessage());
                return memberCount;
            }
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(file, true))) {
            if (needsHeader) {
                writer.println("MemberID,MemberName");
            }
            if (needsLineBreak) {
                writer.println();
            }
            writer.println(newID + "," + name);
        } catch (IOException e) {
            System.out.println("Could not save member: " + e.getMessage());
            return memberCount;
        }
        memberIDs[memberCount] = newID;
        memberNames[memberCount] = name;
        memberCount++;
        System.out.println("Account created successfully!");
        System.out.println("Your Member ID is: " + newID);
        System.out.println("Member discount: 15%");
        return memberCount;
    }
}
