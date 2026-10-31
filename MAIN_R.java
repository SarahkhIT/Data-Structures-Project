import java.util.Scanner;

public class MAIN_R {

    // Display menu options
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
                    // Search riders matching a given city
                    System.out.print("Enter home city: ");
                    String city = scanner.nextLine().trim();
                    printLinkedList(system.searchRidersByHomeCity(city));
                    break;

                case 3:
                    // Search riders by full name
                    System.out.print("Enter rider full name: ");
                    String name = scanner.nextLine().trim();
                    printLinkedList(system.searchRidersByName(name));
                    break;

                case 4:
                    // Read rider details and prompt until email is valid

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
                            Rider rider = new Rider(rId, rName, rPhone, new LinkedList<IRide>(), rEmail, rCity);
                            if (system.addRider(rider)) {
                                System.out.println("Rider added successfully.");
                            } else {
                                System.out.println("Failed to add rider (duplicate ID or email).");
                            }
                            riderAdded = true;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage() + ". Please try again.");
                        }
                    }
                    break;

                case 5:
                    // Display all registered drivers
                    printLinkedList(system.getAllDrivers());
                    break;

                case 6:
                    // Search drivers matching a specific vehicle type
                    System.out.print("Enter vehicle type (SEDAN, LUXURY_SEDAN, SUV, VAN): ");
                    String vTypeStr = scanner.nextLine().trim().toUpperCase();
                    try {
                        VehicleType vt = VehicleType.valueOf(vTypeStr);
                        printLinkedList(system.searchDriversByVehicleType(vt));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid vehicle type.");
                    }
                    break;

                case 7:
                    // Read driver info and handle vehicle input validation

                    int dId;
                    while (true) {
                        System.out.print("Enter driver ID: ");
                        try {
                            dId = Integer.parseInt(scanner.nextLine().trim());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid ID. Please enter a valid integer.");
                        }
                    }
                    System.out.print("Enter full name: ");
                    String dName = scanner.nextLine().trim();

                    boolean driverAdded = false;
                    while (!driverAdded) {
                        System.out.print("Enter phone number (10 digits): ");
                        String dPhone = scanner.nextLine().trim();
                        System.out.print("Enter vehicle plate (e.g. ABC1234): ");
                        String dPlate = scanner.nextLine().trim();
                        System.out.print("Enter vehicle type (SEDAN, LUXURY_SEDAN, SUV, VAN): ");
                        String dTypeStr = scanner.nextLine().trim().toUpperCase();

                        try {
                            VehicleType vt = VehicleType.valueOf(dTypeStr);
                            Driver driver = new Driver(dId, dName, dPhone, new LinkedList<IRide>(), dPlate, vt);
                            if (system.addDriver(driver)) {
                                System.out.println("Driver added successfully.");
                            } else {
                                System.out.println("Failed to add driver (duplicate ID, plate, or error).");
                            }
                            driverAdded = true;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage() + ". Please try again.");
                        }
                    }
                    break;

                case 8:
                    // List all rides sorted alphabetically by pickup location
                    printLinkedList(system.getAllRidesAlphabetically());
                    break;

                case 9:
                    // Search rides by pickup location
                    System.out.print("Enter pickup location: ");
                    String pLoc = scanner.nextLine().trim();
                    printLinkedList(system.searchRidesByPickupLocation(pLoc));
                    break;

                case 10:
                    // Search rides involving a specific rider name
                    System.out.print("Enter rider name: ");
                    String rNameSearch = scanner.nextLine().trim();
                    printLinkedList(system.searchRidesByRiderName(rNameSearch));
                    break;

                case 11:
                    // Display participants of shared rides at a location
                    System.out.print("Enter pickup location: ");
                    String sharedLoc = scanner.nextLine().trim();
                    printLinkedList(system.getSharedRideParticipants(sharedLoc));
                    break;

                case 12:
                    // Schedule a new ride (Private or Shared) with input validation for dates
                    System.out.print("Is this ride PRIVATE or SHARED? (P/S): ");
                    String rideType = scanner.nextLine().trim().toUpperCase();
                    System.out.print("Enter pickup location: ");
                    String pLocation = scanner.nextLine().trim();

                    IDateTime pTime = null;
                    IDateTime dTime = null;

                    // Loop until pickup date/time format is correct
                    while (pTime == null) {
                        System.out.print("Enter pickup time (MM/DD/YYYY HH:MM): ");
                        try {
                            pTime = DateTime.parse(scanner.nextLine().trim());
                        } catch (Exception e) {
                            System.out.println("Invalid date format. Please use MM/DD/YYYY HH:MM");
                        }
                    }

                    // Loop until dropoff date/time format is correct
                    while (dTime == null) {
                        System.out.print("Enter dropoff time (MM/DD/YYYY HH:MM): ");
                        try {
                            dTime = DateTime.parse(scanner.nextLine().trim());
                        } catch (Exception e) {
                            System.out.println("Invalid date format. Please use MM/DD/YYYY HH:MM");
                        }
                    }

                    System.out.print("Enter dropoff location: ");
                    String dLocation = scanner.nextLine().trim();
                    int driverId;
                    while (true) // ID is only numbers
                    {
                        System.out.print("Enter driver ID: ");
                        try {
                            driverId = Integer.parseInt(scanner.nextLine().trim());
                            break; // Exit loop if input is valid
                        } catch (NumberFormatException e) {
                            System.out.println("ID must only contain numbers, try again.");
                        }
                    }

                    if (rideType.startsWith("P")) {
                        int riderId;
                        while (true) // ID is only numbers
                        {
                            System.out.print("Enter rider ID: ");
                            try {
                                riderId = Integer.parseInt(scanner.nextLine().trim());
                                break; // Exit loop if input is valid
                            } catch (NumberFormatException e) {
                                System.out.println("ID must only contain numbers, try again.");
                            }
                        }
                        if (system.schedulePrivateRide(pLocation, pTime, dTime, dLocation, riderId, driverId)) {
                            System.out.println("Private ride scheduled successfully.");
                        } else {
                            System.out.println("Failed to schedule private ride (conflict or invalid user).");
                        }
                    } else if (rideType.startsWith("S")) {
                        int[] riderIds;
                        while (true) {
                            System.out.print("Enter rider IDs (comma-separated): ");
                            String[] rIdsStr = scanner.nextLine().trim().split(",");
                            try {
                                riderIds = new int[rIdsStr.length];
                                for (int i = 0; i < rIdsStr.length; i++) {
                                    riderIds[i] = Integer.parseInt(rIdsStr[i].trim());
                                }
                                break; // Exit loop if input is valid
                            } catch (NumberFormatException e) {
                                System.out.println("IDs must only contain numbers, try again.");
                            }

                        }
                        if (system.scheduleSharedRide(pLocation, pTime, dTime, dLocation, riderIds, driverId)) {
                            System.out.println("Shared ride scheduled successfully.");
                        } else {
                            System.out.println("Failed to schedule shared ride (conflict or invalid user).");
                        }
                    } else {
                        System.out.println("Invalid ride type.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting Ride-Sharing System. Goodbye!");
                    break;

                default:
                    System.out.println("invalid choice, please try again");
            }
        }
    }
}
