// LibrarySystem.java
import java.io.File;
import java.util.*;

/**
 * Manages the collection of library patrons.
 */
public class LibrarySystem {
    private final List<Patron> patrons = new ArrayList<>(); // Stores all patrons

    /**
     * Adds a new patron if the ID does not already exist.
     *
     * @param patron Patron object to add
     */
    public void addPatron(Patron patron) {
        for (Patron p : patrons) {
            if (p.getId().equals(patron.getId())) {
                System.out.println("Error: Patron ID already exists.");
                return;
            }
        }
        patrons.add(patron);
        System.out.println("Patron added successfully.");
    }

    /**
     * Removes a patron by their unique ID.
     *
     * @param id Patron ID to remove
     */
    public void removePatron(String id) {
        boolean removed = patrons.removeIf(p -> p.getId().equals(id));
        if (removed) {
            System.out.println("Patron removed successfully.");
        } else {
            System.out.println("Patron ID not found.");
        }
    }

    /**
     * Lists all patrons in the system.
     */
    public void listPatrons() {
        if (patrons.isEmpty()) {
            System.out.println("No patrons in the system.");
        } else {
            for (Patron p : patrons) {
                System.out.println(p); // uses Patron.toString()
            }
        }
    }

    /**
     * Imports patrons from a text file.
     * Each line should be formatted as: ID - Name - Address - Fine
     *
     * @param filePath Path to the text file
     */
    public void importFromFile(String filePath) {
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split("-");
                if (parts.length == 4) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    String address = parts[2].trim();
                    double fine = Double.parseDouble(parts[3].trim());

                    if (id.matches("\\d{7}") && fine >= 0 && fine <= 250) {
                        addPatron(new Patron(id, name, address, fine));
                    } else {
                        System.out.println("Invalid record skipped: " + Arrays.toString(parts));
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
