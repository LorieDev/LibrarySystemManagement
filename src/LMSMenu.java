// LMSMenu.java
import java.util.Scanner;

/**
 * Handles user interaction with the Library Management System via the console.
 */
public class LMSMenu {
    private final LibrarySystem librarySystem = new LibrarySystem(); // Manages patrons
    private final Scanner scanner = new Scanner(System.in);          // Reads user input

    /**
     * Starts the main menu loop.
     */
    public void start() {
        System.out.print("Enter file path for patron data: ");
        String filePath = scanner.nextLine();
        librarySystem.importFromFile(filePath);
        librarySystem.listPatrons();

        int choice;
        do {
            displayMenu();
            while (!scanner.hasNextInt()) { // Validate input
                System.out.println("Please enter a number between 1 and 4.");
                scanner.next(); // discard invalid input
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addPatron();
                case 2 -> removePatron();
                case 3 -> librarySystem.listPatrons();
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option. Choose 1-4.");
            }
        } while (choice != 4);

        scanner.close(); // Close scanner safely
    }

    /**
     * Displays the menu options to the user.
     */
    private void displayMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Add Patron");
        System.out.println("2. Remove Patron");
        System.out.println("3. List Patrons");
        System.out.println("4. Exit");
        System.out.print("Choose: ");
    }

    /**
     * Adds a new patron manually via user input.
     */
    private void addPatron() {
        System.out.print("Enter 7-digit ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        System.out.print("Enter fine (0 - 250): ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Please enter a valid fine amount (0 - 250).");
            scanner.next(); // discard invalid input
        }
        double fine = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        librarySystem.addPatron(new Patron(id, name, address, fine));
        librarySystem.listPatrons();
    }

    /**
     * Removes a patron by ID.
     */
    private void removePatron() {
        System.out.print("Enter ID to remove: ");
        String id = scanner.nextLine();
        librarySystem.removePatron(id);
        librarySystem.listPatrons();
    }
}
