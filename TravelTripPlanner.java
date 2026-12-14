import java.util.Scanner; // Scanner is needed to take input from the keyboard

public class TravelTripPlanner {

    // Method to print the heading of the program
    public static void printHeader() {
        System.out.println("================================");
        System.out.println("TRAVEL TRIP PLANNER");
        System.out.println("================================");
        System.out.println();
    }

    // Method to show the transport menu and return the selected transport name
    public static String chooseTransport(Scanner sc) {
        System.out.println();
        System.out.println("Choose Transport:");
        System.out.println("1. Bus");
        System.out.println("2. Train");
        System.out.println("3. Flight");
        System.out.println();
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        String transport; // will store the name of the selected transport

        // switch checks the value of 'choice' and picks the matching case
        switch (choice) {
            case 1:
                transport = "Bus";
                break;
            case 2:
                transport = "Train";
                break;
            case 3:
                transport = "Flight";
                break;
            default:
                transport = "Invalid choice";
        }

        return transport;
    }

    // main method: program execution starts from here
    public static void main(String[] args) {

        // Create a Scanner object to read input from the keyboard
        Scanner sc = new Scanner(System.in);

        printHeader();

        // Taking input from the user
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter starting location: ");
        String startLocation = sc.nextLine();

        System.out.print("Enter destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        System.out.print("Enter your budget: ");
        int budget = sc.nextInt();

        // Call the method to get the transport choice
        String transport = chooseTransport(sc);

        // Create a Trip object and pass all the data to its constructor
        Trip trip = new Trip(name, startLocation, destination, days, budget, transport);

        // Display the trip details
        trip.displayTripDetails();

        // Close the Scanner to free resources
        sc.close();
    }
}