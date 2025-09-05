// Patron.java
/**
 * Represents a library patron with an ID, name, address, and overdue fine.
 */
public class Patron {
    private final String id;       // Unique 7-digit ID
    private final String name;     // Patron's full name
    private final String address;  // Patron's address
    private double overdueFine;    // Overdue fine amount

    /**
     * Constructs a new Patron object.
     *
     * @param id          Unique 7-digit ID
     * @param name        Patron's name
     * @param address     Patron's address
     * @param overdueFine Initial overdue fine amount
     */
    public Patron(String id, String name, String address, double overdueFine) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.overdueFine = overdueFine;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getOverdueFine() {
        return overdueFine;
    }

    // Setter for overdue fine
    public void setOverdueFine(double fine) {
        this.overdueFine = fine;
    }

    /**
     * Returns a string representation of the Patron object.
     */
    @Override
    public String toString() {
        return String.format("%s - %s - %s - $%.2f", id, name, address, overdueFine);
    }
}
