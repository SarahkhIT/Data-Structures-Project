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

    // Print the contents of a linked list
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
            try {

                switch (choice) {
                    case 1:
                        // Display all registered riders
                        printLinkedList(system.getAllRiders());
                        break;
                    // Search for a rider by ID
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
                        // List all rides alphabetically by pickup location
                        printLinkedList(system.getAllRidesAlphabetically());
                        break;

                    case 5:
                        // Show the schedule of a rider or a driver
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
                        // Show the size and height of each index
                        for (IndexName index : IndexName.values()) {
                            int size = system.indexSize(index);
                            int height = system.indexHeight(index);

                            int minHeight = 0;
                            int capacity = 0;
                            while (capacity < size) {
                                minHeight++;
                                capacity = capacity * 2 + 1;
                            }
                            System.out.println(
                                    index + "| Size: " + size + " | Height: " + height + " | Minimum Height: "
                                            + minHeight);
                        }
                        break;

                    case 7:
                        // Add a rider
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
                                    System.out
                                            .println("Failed to add rider (a rider with the same ID already exists).");
                                }
                                riderAdded = true;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Error: " + e.getMessage() + ". Please try again.");
                            }
                        }
                        break;

                    case 8:
                        // get start and end date/time to search for rides in this range
                        System.out.print("Enter start date and time (MM/DD/YYYY HH:MM): ");
                        IDateTime startRange = DateTime.parse(scanner.nextLine().trim());

                        System.out.print("Enter end date and time (MM/DD/YYYY HH:MM): ");
                        IDateTime endRange = DateTime.parse(scanner.nextLine().trim());

                        printLinkedList(system.searchRidesByPickupTimeRange(startRange, endRange));
                        break;

                    case 9:
                        // read time slot and vehicle type to find available drivers
                        System.out.print("Enter start date and time (MM/DD/YYYY HH:MM): ");
                        IDateTime slotStart = DateTime.parse(scanner.nextLine().trim());

                        System.out.print("Enter end date and time (MM/DD/YYYY HH:MM): ");
                        IDateTime slotEnd = DateTime.parse(scanner.nextLine().trim());

                        ITimeSlot driverSlot = new TimeSlot(slotStart, slotEnd);

                        System.out.print("Enter vehicle type (SEDAN / LUXURY_SEDAN / SUV / VAN): ");
                        VehicleType vType = VehicleType.valueOf(scanner.nextLine().trim().toUpperCase());

                        printLinkedList(system.findAvailableDrivers(driverSlot, vType));
                        break;

                    case 10:
                        // ask user if the ride is private or shared then read ride details
                        System.out.print("Enter ride type (1 for Private, 2 for Shared): ");
                        int rideType = Integer.parseInt(scanner.nextLine().trim());

                        System.out.print("Enter pickup location: ");
                        String pickupLocation = scanner.nextLine().trim();

                        System.out.print("Enter dropoff location: ");
                        String dropoffLocation = scanner.nextLine().trim();

                        System.out.print("Enter pickup date and time (MM/DD/YYYY HH:MM): ");
                        IDateTime pickupTime = DateTime.parse(scanner.nextLine().trim());

                        System.out.print("Enter dropoff date and time (MM/DD/YYYY HH:MM): ");
                        IDateTime dropoffTime = DateTime.parse(scanner.nextLine().trim());

                        ITimeSlot rideSlot = new TimeSlot(pickupTime, dropoffTime);

                        System.out.print("Enter driver ID: ");
                        int driverId = Integer.parseInt(scanner.nextLine().trim());

                        if (rideType == 1) {
                            // read single rider ID and schedule a private ride
                            System.out.print("Enter rider ID: ");
                            int riderId = Integer.parseInt(scanner.nextLine().trim());

                            int newRideId = system.schedulePrivateRide(pickupLocation, dropoffLocation, rideSlot,
                                    riderId,
                                    driverId);
                            if (newRideId != -1) {
                                System.out.println("Private ride added. Ride ID: " + newRideId);
                            } else {
                                System.out.println("Could not add private ride.");
                            }
                        } else if (rideType == 2) {
                            // read number of riders and their IDs then schedule a shared ride
                            System.out.print("Enter number of riders: ");
                            int count = Integer.parseInt(scanner.nextLine().trim());

                            int[] riderIds = new int[count];
                            for (int i = 0; i < count; i++) {
                                System.out.print("Enter rider " + (i + 1) + " ID: ");
                                riderIds[i] = Integer.parseInt(scanner.nextLine().trim());
                            }

                            int newRideId = system.scheduleSharedRide(pickupLocation, dropoffLocation, rideSlot,
                                    riderIds,
                                    driverId);
                            if (newRideId != -1) {
                                System.out.println("Shared ride added. Ride ID: " + newRideId);
                            } else {
                                System.out.println("Could not add shared ride.");
                            }
                        } else {
                            System.out.println("Invalid ride type.");
                        }
                        break;

                    case 11:
                        // read ride ID and cancel the ride from the system
                        System.out.print("Enter ride ID to cancel: ");
                        int cancelRideId = Integer.parseInt(scanner.nextLine().trim());

                        if (system.cancelRide(cancelRideId)) {
                            System.out.println("Ride cancelled successfully.");
                        } else {
                            System.out.println("Ride not found.");
                        }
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
                        // Exit the program
                        System.out.println("Exiting the program.");
                        break;

                    default:
                        System.out.println("invalid choice, please try again");
                }
            } catch (Exception e) {
                System.out.println("Invalid input, try again.");
            }
        }
    }
}
