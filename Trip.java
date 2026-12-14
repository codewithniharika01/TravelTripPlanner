// Trip class: stores all the details of one trip
public class Trip {

    // Private variables: they can only be used inside this class
    private String name;
    private String startLocation;
    private String destination;
    private int days;
    private int budget;
    private String transport;

    // Constructor: runs automatically when a new Trip object is created
    public Trip(String name, String startLocation, String destination,
                int days, int budget, String transport) {
        this.name = name;
        this.startLocation = startLocation;
        this.destination = destination;
        this.days = days;
        this.budget = budget;
        this.transport = transport;
    }

    // Method to display all trip details in a formatted way
    public void displayTripDetails() {
        System.out.println();
        System.out.println("========== YOUR TRIP ==========");
        System.out.println();
        System.out.println("Name: " + name);
        System.out.println("From: " + startLocation);
        System.out.println("Destination: " + destination);
        System.out.println("Days: " + days);
        System.out.println("Budget: Rs. " + budget);
        System.out.println("Transport: " + transport);
        System.out.println();
        System.out.println("Have a Happy Journey!");
    }
}
