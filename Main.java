import java.util.Scanner;

public class Main {

    // Display menu options
    
    private static void printMenu() {
        System.out.println("\n====== Ride Sharing System Menu ======");
        System.out.println("1. List all riders.");
        System.out.println("2. Search for a rider by ID (with key comparisons).");
        System.out.println("3. Search for riders by home city.");
        System.out.println("4. List all rides alphabetically by pickup location.");
        System.out.println("5. Show the schedule of a rider or a driver.");
        System.out.println("6. Show the size and height of each index.");
        System.out.println("7. Add a rider.");
        System.out.println("8. List the rides whose pickup time falls in a range.");
        System.out.println("9. Find available drivers of a vehicle type for a time slot.");
        System.out.println("10. Add a ride.");
        System.out.println("11. Cancel a ride.");
        System.out.println("12. Remove a rider.");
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

        // Load data from CSV files automatically
       int ridersLoaded = system.loadRidersFromCSV("riders_100.csv");
        int driversLoaded = system.loadDriversFromCSV("drivers_30.csv");
        int ridesLoaded = system.loadRidesFromCSV("rides_40.csv");

        if (ridersLoaded == -1) {
            System.out.println("Error loading riders from CSV.");
        } else {
            System.out.println("Loaded " + ridersLoaded + " riders from CSV.");
        }
        if (driversLoaded == -1) {
            System.out.println("Error loading drivers from CSV.");
        } else {
            System.out.println("Loaded " + driversLoaded + " drivers from CSV.");
        }
        if (ridesLoaded == -1) {
            System.out.println("Error loading rides from CSV.");
        } else {
            System.out.println("Loaded " + ridesLoaded + " rides from CSV.");
        }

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
                    printLinkedList(system.getAllRidesAlphabetically());
                    break;
                   

                case 5:
                    System.out.print("Enter 'rider' or 'driver': ");
                    String type = scanner.nextLine().trim().toLowerCase();
                    if (!type.equals("rider") && !type.equals("driver")) {
                        System.out.println("Invalid type. Please enter 'rider' or 'driver'.");
                        break;
                    }

                    int id;
                    while (true) // ID is only numbers
                    {
                        System.out.print("Enter ID: ");
                        try {
                            id = Integer.parseInt(scanner.nextLine().trim());
                            break; // Exit loop if input is valid
                        } catch (NumberFormatException e) {
                            System.out.println("ID must only contain numbers, try again.");
                        }
                    }

                    IPerson person;
                    if (type.equals("rider")) {
                        person = system.searchRiderById(id);
                    } else {
                        person = system.searchDriverById(id);
                    }
                    if (person == null)
                        System.out.println("No " + type + " found with ID: " + id);
                    else {
                        printLinkedList(person.getSchedule().inOrder());
                    }
                    break;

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
                    // Remove a rider and cascade delete their rides
                    int removeRiderId;
                    while (true) {
                        System.out.print("Enter rider ID to remove: ");
                        try {
                            removeRiderId = Integer.parseInt(scanner.nextLine().trim());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("ID must only contain numbers, try again.");
                        }
                    }
                    if (system.removeRider(removeRiderId)) {
                        System.out.println("Rider with ID " + removeRiderId + " removed successfully.");
                    } else {
                        System.out.println("No rider found with ID " + removeRiderId + ".");
                    }
                    break;
                case 0:
                    System.out.println("Exiting the program.");
                    break;

                default:
                    System.out.println("invalid choice, please try again");
            }
        }
    }
}
