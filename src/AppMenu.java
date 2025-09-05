// AppMenu.java

// Name: Lorvezline Donassaint
// Class: CEN-3024-13950
//Date: 09/05/2025

/**
 * Main application class for the Library Management System (LMS).
 * This class contains the entry point of the program.
 * It initializes the menu and starts the console-based LMS.
 */
public class AppMenu {
    /**
     * Main method — program entry point.
     *
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Create an instance of the LMS menu
        LMSMenu menu = new LMSMenu();

        // Start the menu loop to interact with the user
        menu.start();
    }
}
