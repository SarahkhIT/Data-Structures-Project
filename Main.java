import java.util.Scanner;

public class Main {

    // Display menu options
    //Fatimah
    private static void printMenu() {
        System.out.println("\n====== Ride Sharing System Menu ======");
        System.out.println("1. List all riders.");
        System.out.println("2. Search for riders by home city.");
        System.out.println("3. Search for riders by name.");
        System.out.println("4. Add a rider.");
        System.out.println("5. List all drivers.");
        System.out.println("6. Search for drivers by vehicle type.");
        System.out.println("7. Add a driver.");
        System.out.println("8. List all rides alphabetically by pickup location.");
        System.out.println("9. Search for rides by pickup location.");
        System.out.println("10. Search for rides by rider name.");
        System.out.println("11. List the participants of a shared ride by pickup location.");
        System.out.println("12. Add a ride.");
        System.out.println("0. Exit the program.");
    }

    private static <T> void printLinkedList(LinkedList<T> list) {
        if (list == null || list.empty()) {
            System.out.println("No results found.");
            return;
        }

        list.findFirst();
        while (true) {
            System.out.println(list.retrieve());
            if (!list.last())
                list.findNext();
            else
                break;
        }
    }

    public static void main(String[] args) {
        IRideSharingSystem system = new RideSharingSystem();
// Fatimah
        // Load data from CSV files automatically
        if (!system.loadRidersFromCSV("riders_100.csv"))
            System.out.println("Failed to load riders from CSV.");
        if (!system.loadDriversFromCSV("drivers_30.csv"))
            System.out.println("Failed to load drivers from CSV.");
        if (!system.loadRidesFromCSV("rides_40.csv"))
            System.out.println("Failed to load rides from CSV.");

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        // Loop until the user chooses 0 to exit
        while (choice != 0) {
            printMenu();
            System.out.print("Enter choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    // Display all registered riders
                    printLinkedList(system.getAllRiders());
                    break;

                case 2:
                    int searchId;
                    while (true) // ID is only numbers
                    {
                        System.out.print("Enter rider ID: ");
                        try {
                            searchId = Integer.parseInt(scanner.nextLine().trim());
                            break; // Exit loop if input is valid
                        } catch (NumberFormatException e) {
                            System.out.println("ID must only contain numbers, try again.");
                        }
                        }

                        IRider rider = system.searchRiderById(searchId);
                        if (rider != null) {
                            System.out.println("Rider found: " + rider);
                        } else {
                            System.out.println("Rider not found.");
                        }
                        System.out.println("Key comparisons: " + system.nbKeyCompRiderById(searchId));
                        break;
            
                case 3:
                    // Search riders by home city
                    System.out.print("Enter home city: ");
                    String city = scanner.nextLine().trim();
                    printLinkedList(system.searchRidersByHomeCity(city));
                    break;

                case 4:
                    // Fatimah
                   

                case 5:
                    // Fatimah

                case 6:
                    for (IndexName index : IndexName.values())
                    {
                        int size = system.indexSize(index);
                        int height = system.indexHeight (index);

                        int minHeight = 0;
                        int capacity = 0;
                        while (capacity < size)
                        {
                            minHeight++;
                            capacity = capacity *2 +1;
                        }
                        System.out.println(index + "| Size: " + size + " | Height: " + height + " | Minimum Height: " + minHeight);
                        }
                        break;

                case 7:
               
                    int rId;
                    while (true) // ID is only numbers
                    {
                        System.out.print("Enter rider ID: ");
                        try {
                            rId = Integer.parseInt(scanner.nextLine().trim());
                            break; // Exit loop if input is valid
                        } catch (NumberFormatException e) {
                            System.out.println("ID must only contain numbers, try again.");
                        }
                    }

                    System.out.print("Enter full name: ");
                    String rName = scanner.nextLine().trim();

                    System.out.print("Enter home city: ");
                    String rCity = scanner.nextLine().trim();

                    boolean riderAdded = false;
                    while (!riderAdded) {
                        System.out.print("Enter phone number (10 digits): ");
                        String rPhone = scanner.nextLine().trim();
                        System.out.print("Enter email: ");
                        String rEmail = scanner.nextLine().trim();
                        try {
                            Rider newRider = new Rider(rId, rName, rEmail, rPhone, rCity);
                            if (system.addRider(newRider)) {
                                System.out.println("Rider added successfully.");
                            } else {
                                System.out.println("Failed to add rider (a rider with the same ID already exists).");
                            }
                            riderAdded = true;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage() + ". Please try again.");
                        }
                    }
                    break;

// Lena cases 8-11
                case 8:
                    // List all rides alphabetically by pickup location
                    printLinkedList(system.getAllRidesAlphabetically());
                    break;

                case 9:
                    // Search for rides by pickup location
                    System.out.print("Enter pickup location: ");
                    String pLoc = scanner.nextLine().trim();
                    printLinkedList(system.searchRidesByPickupLocation(pLoc));
                    break;
                    
                case 10:
                    // Search for rides by rider name
                    System.out.print("Enter rider name: ");
                    String searchRiderName = scanner.nextLine().trim();
                    printLinkedList(system.searchRidesByRiderName(searchRiderName));
                    break;

                case 11:
                   // List the participants of a shared ride by ride ID
                    int sRideId;
                    while (true) {
                        System.out.print("Enter shared ride ID: ");
                        try {
                            sRideId = Integer.parseInt(scanner.nextLine().trim());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("ID must only contain numbers, try again.");
                        }
                    }
                    printLinkedList(system.getSharedRideParticipants(sRideId));
                    break;

                case 12:
                    // Fatimah
                case 0:
                    // Fatimah

                default:
                    System.out.println("invalid choice, please try again");
            }
        }
    }
}
