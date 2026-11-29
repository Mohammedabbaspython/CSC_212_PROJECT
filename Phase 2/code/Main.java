import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static RideSharingSystem rideSystem = new RideSharingSystem();

    public static void main(String args[]) {
        // loading
        int nrr = rideSystem.loadRidersFromCSV("Phase 2/riders_100.csv");
        int nd = rideSystem.loadDriversFromCSV("Phase 2/drivers_30.csv");
        int nr = rideSystem.loadRidesFromCSV("Phase 2/rides_40.csv");

        if (nrr == -1) {
            System.out.println("loading riders failed");
        } else {
            System.out.println(nrr + " riders were loaded.");
        }

        if (nd == -1) {
            System.out.println("loading drivers failed");
        } else {
            System.out.println(nd + " drivers were loaded.");
        }

        if (nr == -1) {
            System.out.println("loading rides failed");
        } else {
            System.out.println(nr + " rides were loaded.");
        }

        String option;
        do {
            printMenu();
            System.out.print("Enter option: ");
            option = input.nextLine();
            switch (option) {
                case "1":
                    printRiders();
                    break;

                case "2":
                    searchRidersById();
                    break;

                case "3":
                    // Search for riders by home city
                    searchRidersByHomeCity();
                    break;

                case "4":
                    // List all rides alphabetically by pickup location
                    printRides(rideSystem.getAllRidesAlphabetically());
                    break;

                case "5":
                    // Show the schedule of a rider or a driver
                    showSchedule();
                    break;

                case "6":
                    // Show statistics for all nine indexes
                    showIndexStatistics();
                    break;
                case "7":
                    // Add a rider
                    addRider();
                    break;
                case "8":
                    // List all rides within a pickup time range
                    ridesWithinRange();
                    break;
                case "9":
                    findAvailableDrivers();
                    break;
                case "10":
                    // Add a ride
                    addRide();
                    break;
                case "11":
                    // cancel a ride
                    cancelRide();
                    break;
                case "12":
                    // remove Rider
                    removeRider();
                    break;
                case "0":
                    System.out.println("Exiting the program....");
                    break;
                default: {
                    System.out.println("Invalid option. Please try again.");
                }
            }
        } while (!option.equals("0"));
        input.close();
    }

    private static void printRides(LinkedList<IRide> allRides) {
        if (allRides.empty()) {
            System.out.println("There are no scheduled rides.");
            return;
        }

        System.out.println("Rides: ");

        allRides.findFirst();

        while (!allRides.last()) {
            System.out.println(allRides.retrieve());
            allRides.findNext();
        }

        System.out.println(allRides.retrieve());
    }

    private static void printMenu() {
        System.out.println("1. List all riders");
        System.out.println("2. Search for a rider by ID (with number of key comparisons)");
        System.out.println("3. Search for riders by home city");
        System.out.println("4. List all rides alphabetically by pickup location");
        System.out.println("5. Show the schedule of rider or driver");
        System.out.println("6. Show indexes statistics");
        System.out.println("7. Add a rider");
        System.out.println("8. List all rides within a pickup time range");
        System.out.println("9. List available drivers of a given vehicle type for a given time slot");
        System.out.println("10. Add a ride");
        System.out.println("11. Cancel a ride");
        System.out.println("12. Remove a rider");
        System.out.println("0. Exit");
    }

    private static void printRiders() {
        System.out.println("Here is the list of all the riders in the system: ");
        LinkedList<IRider> allRiders = rideSystem.getAllRiders();
        if (allRiders.empty()) {
            System.out.println("There is no riders.");
        } else {
            allRiders.findFirst();
            while (!allRiders.last()) {
                System.out.println(allRiders.retrieve().toString());
                allRiders.findNext();
            }
            System.out.println(allRiders.retrieve().toString());
        }
    }

    private static void searchRidersByHomeCity() {
        System.out.println("Enter Home City: ");
        String homeCity = input.nextLine();
        LinkedList<IRider> foundHomeCityRider = rideSystem.searchRidersByHomeCity(homeCity);
        if (foundHomeCityRider.empty()) {
            System.out.println("There is no riders.");
        } else {
            foundHomeCityRider.findFirst();
            while (!foundHomeCityRider.last()) {
                System.out.println(foundHomeCityRider.retrieve().toString());
                foundHomeCityRider.findNext();
            }
            System.out.println(foundHomeCityRider.retrieve().toString());
        }
    }

    private static void addRider() {
        System.out.print("Enter Rider ID: ");

        int id = takeIntInput();
        System.out.print("Enter Rider Name: ");
        String RiderName = input.nextLine();
        System.out.print("Enter Phone Number: ");
        String phoneNumber = input.nextLine();
        System.out.print("Enter Email: ");
        String email = input.nextLine();
        System.out.print("Enter Home City: ");
        String RiderHomeCity = input.nextLine();
        try {
            IRider newRider = new Rider(id, RiderName, email, phoneNumber, RiderHomeCity);
            if (rideSystem.addRider(newRider)) {
                System.out.println("Rider added successfully.");
            } else {
                System.out.println("Failed to add rider.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchRidersById() {
        System.out.println("Enter Rider ID: ");
        int id = takeIntInput();
        IRider foundRider = rideSystem.searchRiderById(id);
        if (foundRider == null) {
            System.out.println("There is no rider with the given ID.");
        } else {
            System.out.println(foundRider.toString());
        }
        System.out.println("Number of key comparisons: " + rideSystem.nbKeyCompRiderById(id));
    }

    private static void addRide() {
        // success
        int rideId;

        // ride type
        System.out.println("Ride types:\n1-Private Ride\n2-Shared Ride.");
        int rideType = takeChoiceInput(2);

        // pickup/dropoff datetime
        IDateTime pickupDateTime;
        IDateTime dropoffDateTime;
        ITimeSlot timeSlot;

        while (true) {
            try {
                System.out.println("Enter pickup time (the format is MM/DD/YYYY HH:MM): ");
                pickupDateTime = new DateTime(input.nextLine());

                System.out.println("Enter dropoff time (the format is MM/DD/YYYY HH:MM): ");
                dropoffDateTime = new DateTime(input.nextLine());

                timeSlot = new TimeSlot(pickupDateTime, dropoffDateTime);

                break;
            } catch (IllegalArgumentException e) {
                System.out.println("invalid date time format OR invalid timeslot try again");
                continue;
            }
        }

        // pickup/dropoff location
        System.out.println("Enter pickup location: ");
        String pickupLocation = input.nextLine();

        System.out.println("Enter dropoff location: ");
        String dropoffLocation = input.nextLine();

        // driver id
        System.out.println("Enter driver ID: ");
        int driverId = takeIntInput();

        if (rideType == 1) {
            // rider id
            System.out.println("Enter rider ID: ");
            int riderId = takeIntInput();

            // schedule private ride
            rideId = rideSystem.schedulePrivateRide(pickupLocation, dropoffLocation, timeSlot, riderId, driverId);
        } else {
            // riders ids
            System.out.println("Enter the number of riders: ");

            int nriders = takePositiveIntInput();

            while (nriders < 2) {
                System.out.println("Share Ride must have at least 2 riders");
                nriders = takePositiveIntInput();
            }

            int[] ridersIds = new int[nriders];

            for (int i = 0; i < nriders; i++) {
                System.out.print("Enter ID for Rider " + (1 + i) + ": ");
                ridersIds[i] = takeIntInput();
            }

            rideId = rideSystem.scheduleSharedRide(pickupLocation, dropoffLocation, timeSlot, ridersIds, driverId);
        }

        if (rideId != -1) {
            System.out.println("Ride Scheduled Successfully!\nRide id is " + rideId);
        } else {
            System.out.println("Ride Scheduling Failed!");
        }
    }

    // handles input
    public static int takeIntInput() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    private static int takeChoiceInput(int numOfOptions) {
        while (true) {
            System.out.print("Choose an option: ");

            int choice = takeIntInput();

            if (choice >= 1 && choice <= numOfOptions) {
                return choice;
            }

            System.out.println(
                    "\tInvalid input. Please enter an integer between 1 and " + numOfOptions);
        }
    }

    private static int takePositiveIntInput() {
        while (true) {
            int value = takeIntInput();

            if (value > 0) {
                return value;
            }

            System.out.println("Invalid input. Please enter a positive integer.");
        }
    }

    private static void showSchedule() {
        System.out.println("1. Rider\n2. Driver");
        int personType = takeChoiceInput(2);

        System.out.print("Enter ID: ");
        int id = takeIntInput();

        if (personType == 1) {
            IRider rider = rideSystem.searchRiderById(id);
            if (rider == null) {
                System.out.println("There is no rider with the given ID.");
            } else {
                printRides(rider.getSchedule().inOrder());
            }
        } else {
            IDriver driver = rideSystem.searchDriverById(id);
            if (driver == null) {
                System.out.println("There is no driver with the given ID.");
            } else {
                printRides(driver.getSchedule().inOrder());
            }
        }
    }

    private static void showIndexStatistics() {
        for (IndexName index : IndexName.values()) {
            int size = rideSystem.indexSize(index);
            int height = rideSystem.indexHeight(index);
            int minimumHeight = size == 0
                    ? 0
                    : 32 - Integer.numberOfLeadingZeros(size);

            System.out.println(index + ": size=" + size
                    + ", height=" + height
                    + ", minimum possible height=" + minimumHeight);
        }
    }

    private static void searchDriversByVehicleType() {
        System.out.println("Enter VehicleType (SEDAN, LUXURY_SEDAN, SUV, VAN): ");
        try {
            VehicleType vehicleType = VehicleType.valueOf(input.nextLine().trim().toUpperCase());// Converts String to
                                                                                                 // Enum
            LinkedList<IDriver> foundVehicleTypeDriver = rideSystem.searchDriversByVehicleType(vehicleType);
            if (foundVehicleTypeDriver.empty()) {
                System.out.println("There are no drivers with this vehicle type.");
            } else {
                foundVehicleTypeDriver.findFirst();
                while (!foundVehicleTypeDriver.last()) {
                    System.out.println(foundVehicleTypeDriver.retrieve().toString());
                    foundVehicleTypeDriver.findNext();
                }
                System.out.println(foundVehicleTypeDriver.retrieve().toString());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid vehicle type entered.");
        }
    }

    private static void addDriver() {
        System.out.print("Enter Driver ID: ");

        int id = takeIntInput();
        System.out.print("Enter Driver Name: ");
        String DriverName = input.nextLine();
        System.out.print("Enter Phone Number: ");
        String phoneNumber = input.nextLine();
        System.out.print("Enter Vehicle Plate: ");
        String vehiclePlate = input.nextLine();
        System.out.print("Enter Vehicle Type (SEDAN, LUXURY_SEDAN, SUV, VAN): ");
        try {
            // Converts String to Enum
            VehicleType vehicleType = VehicleType.valueOf(input.nextLine().trim().toUpperCase());
            IDriver newDriver = new Driver(id, DriverName, phoneNumber, vehiclePlate, vehicleType);
            if (rideSystem.addDriver(newDriver)) {
                System.out.println("Driver added successfully.");
            } else {
                System.out.println("Failed to add driver.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelRide() {
        System.out.println("Enter Ride ID: ");
        int id = takeIntInput();

        if (rideSystem.cancelRide(id)) {
            System.out.println("Ride canceled successfully.");
        } else {
            System.out.println("Failed");
        }

    }

    private static void removeRider() {
        System.out.println("Enter Rider ID: ");
        int id = takeIntInput();

        if (rideSystem.removeRider(id)) {
            System.out.println("Rider removed successfully.");
        } else {
            System.out.println("Failed");
        }
    }

    private static void ridesWithinRange() {
        // pickup/dropoff datetime
        IDateTime from;
        IDateTime to;

        while (true) {
            try {
                System.out.println("Enter start of pickup time range (the format is MM/DD/YYYY HH:MM): ");
                from = new DateTime(input.nextLine());

                System.out.println("Enter end of pickup time range (the format is MM/DD/YYYY HH:MM): ");
                to = new DateTime(input.nextLine());

                break;
            } catch (IllegalArgumentException e) {
                System.out.println("invalid date time format try again");
                continue;
            }
        }

        printRides(rideSystem.searchRidesByPickupTimeRange(from, to));
    }

    private static void findAvailableDrivers() {
        VehicleType vehicleType;

        while (true) {
            System.out.println("Enter VehicleType (SEDAN, LUXURY_SEDAN, SUV, VAN): ");
            try {
                vehicleType = VehicleType.valueOf(input.nextLine().trim().toUpperCase());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid vehicle type entered. Try again.");
            }
        }

        ITimeSlot timeSlot;

        while (true) {
            try {
                System.out.println("Enter pickup time (MM/DD/YYYY HH:MM): ");
                IDateTime start = new DateTime(input.nextLine());

                System.out.println("Enter drop-off time (MM/DD/YYYY HH:MM): ");
                IDateTime end = new DateTime(input.nextLine());

                timeSlot = new TimeSlot(start, end);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid date/time or time slot. Please try again.");
            }
        }

        LinkedList<IDriver> available =
                rideSystem.findAvailableDrivers(timeSlot, vehicleType);

        if (available.empty()) {
            System.out.println("No available drivers for that vehicle type and time slot.");
            return;
        }

        System.out.println("Available drivers:");
        available.findFirst();

        while (!available.last()) {
            System.out.println(available.retrieve());
            available.findNext();
        }

        System.out.println(available.retrieve());
    }
    
}
