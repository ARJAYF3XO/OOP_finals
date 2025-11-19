package finals_draft_oop;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

public class BlockedUsers {
    private final Set<String> blocked = new HashSet<>();
    private final File file;

    public BlockedUsers(String filePath) {
        this.file = new File(filePath);
        load();
    }

    public boolean isBlocked(String pseudoName) {
        return blocked.contains(pseudoName);
    }

    public void block(String pseudoName) {
        if (blocked.add(pseudoName)) {
            persist();
        }
    }

    private void load() {
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) blocked.add(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Failed to load blocked users: " + e.getMessage());
        }
    }

    private void persist() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, false))) {
            for (String s : blocked) {
                bw.write(s);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to write blocked users: " + e.getMessage());
        }
    }
}
