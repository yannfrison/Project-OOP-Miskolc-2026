package Rental_Service;

import java.util.Scanner;

public class FilterManager {

    //Filter for car
    public void searchCarWithFilter(List l) {
        Scanner scanner = new Scanner(System.in);
        List currentList = new List();

        Element_List tempStart = l.getFirst();
        while (tempStart != null) {
            if (tempStart.getValue() instanceof Car) {
                currentList.addEnd(tempStart.getValue());
            }
            tempStart = tempStart.getNext();
        }

        boolean end = false;
        while (!end) {
            System.out.println("\n--- CAR FILTER MENU ---");
            System.out.println("Filter available:");
            System.out.println("brand");
            System.out.println("model");
            System.out.println("price");
            System.out.println("available");
            System.out.println("plate");
            System.out.println("type");
            System.out.println("km");
            System.out.println("lastcontrol");
            System.out.println("buildingdate");
            System.out.println("color");
            System.out.println("doors: number of doors");
            System.out.println("seats: number of seats");
            System.out.println("trunk: trunk capacity");
            System.out.println("automatic: is automatic");
            System.out.println("Commands available:");
            System.out.println("view: View the result:");
            System.out.println("end");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("end")) {
                System.out.println("\n--- FINAL SEARCH RESULTS ---");
                printCarList(currentList); // Automatic print
                end = true;
                continue;
            }
            if (choice.equals("view")) {
                printCarList(currentList);
                continue;
            }

            List nextList = new List();
            Element_List temp = currentList.getFirst();

            switch (choice) {
                // basic vehicle filter
                case "brand":
                    System.out.print("Enter the brand: ");
                    String brand = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getBrand().equalsIgnoreCase(brand)) {
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "model":
                    System.out.print("Enter the model: ");
                    String model = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getModel().equalsIgnoreCase(model)) {
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "price":
                    System.out.print("Enter the maximum price per day (<): ");
                    double maxPrice = scanner.nextDouble(); scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getPricePerDay() < maxPrice){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "available":
                    System.out.print("Is it available? (yes/no): ");
                    boolean avail = scanner.nextLine().equalsIgnoreCase("yes");
                    while (temp != null) {
                        if (temp.getValue().getAvailable() == avail){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "plate":
                    System.out.print("Enter the license plate: ");
                    String plate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getLicensePlate().equalsIgnoreCase(plate)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "type":
                    System.out.print("Enter the type (eco, elec, family, pro): ");
                    String type = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().type.name().equalsIgnoreCase(type)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "km":
                    System.out.print("Enter the maximum kilometers (<): ");
                    int maxKm = scanner.nextInt(); scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getNumberOfKilometer() < maxKm){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "lastcontrol":
                    System.out.print("Enter max control date (yyyy-MM-dd HH:mm:ss): ");
                    String maxCtrlDate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getLastControlDate().compareTo(maxCtrlDate) < 0){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "buildingdate":
                    System.out.print("Enter max building date (yyyy-MM-dd HH:mm:ss): ");
                    String maxBuildDate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getBuildingDate().compareTo(maxBuildDate) < 0){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "color":
                    System.out.print("Enter the color (red, blue, green...): ");
                    String color = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getColor().name().equalsIgnoreCase(color)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;

                //specific car filter
                case "doors":
                    System.out.print("Enter the minimum number of doors (>): ");
                    int minDoors = scanner.nextInt(); scanner.nextLine();
                    while (temp != null) {
                        Car c = (Car) temp.getValue();
                        if (c.getNumberOfDoors() > minDoors){
                            nextList.addEnd(c);
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "seats":
                    System.out.print("Enter the minimum number of seats (>): ");
                    int minSeats = scanner.nextInt(); scanner.nextLine();
                    while (temp != null) {
                        Car c = (Car) temp.getValue();
                        if (c.getNumberOfSeats() > minSeats){
                            nextList.addEnd(c);
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "trunk":
                    System.out.print("Enter the minimum trunk capacity (>): ");
                    double minTrunk = scanner.nextDouble(); scanner.nextLine();
                    while (temp != null) {
                        Car c = (Car) temp.getValue();
                        if (c.getTrunkCapacity() > minTrunk){
                            nextList.addEnd(c);
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "automatic":
                    System.out.print("Is it automatic? (yes/no): ");
                    boolean isAuto = scanner.nextLine().equalsIgnoreCase("yes");
                    while (temp != null) {
                        Car c = (Car) temp.getValue();
                        if (c.getIsAutomatic() == isAuto){
                            nextList.addEnd(c);
                        }
                        temp = temp.getNext();
                    }
                    break;

                default:
                    System.out.println("Unknown filter. Please try again.");
                    continue;
            }

            currentList = nextList;
            System.out.println("Filter applied. Vehicles remaining: " + currentList.getLongueur());
        }
    }

    //Filter for Truck
    public void searchTruckWithFilter(List l) {
        Scanner scanner = new Scanner(System.in);
        List currentList = new List();

        Element_List tempStart = l.getFirst();
        while (tempStart != null) {
            if (tempStart.getValue() instanceof Truck) {
                currentList.addEnd(tempStart.getValue());
            }
            tempStart = tempStart.getNext();
        }

        boolean end = false;
        while (!end) {
            System.out.println("\n--- TRUCK FILTER MENU ---");
            System.out.println("Filter available:");
            System.out.println("brand");
            System.out.println("model");
            System.out.println("price");
            System.out.println("available");
            System.out.println("plate");
            System.out.println("type");
            System.out.println("km");
            System.out.println("lastcontrol");
            System.out.println("buildingdate");
            System.out.println("color");
            System.out.println("capacity");
            System.out.println("volume");
            System.out.println("axles");
            System.out.println("Commands available:");
            System.out.println("view: View the result:");
            System.out.println("end");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("end")) {
                System.out.println("\n--- FINAL SEARCH RESULTS ---");
                printTruckList(currentList);
                end = true;
                continue;
            }
            if (choice.equals("view")) { printTruckList(currentList); continue; }

            List nextList = new List();
            Element_List temp = currentList.getFirst();

            switch (choice) {
                // basic vehicle filter
                case "brand":
                    System.out.print("Enter the brand: ");
                    String brand = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getBrand().equalsIgnoreCase(brand)) {
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "model":
                    System.out.print("Enter the model: ");
                    String model = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getModel().equalsIgnoreCase(model)) {
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "price":
                    System.out.print("Enter the maximum price per day (<): ");
                    double maxPrice = scanner.nextDouble(); scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getPricePerDay() < maxPrice){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "available":
                    System.out.print("Is it available? (yes/no): ");
                    boolean avail = scanner.nextLine().equalsIgnoreCase("yes");
                    while (temp != null) {
                        if (temp.getValue().getAvailable() == avail){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "plate":
                    System.out.print("Enter the license plate: ");
                    String plate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getLicensePlate().equalsIgnoreCase(plate)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "type":
                    System.out.print("Enter the type (eco, elec, family, pro): ");
                    String type = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().type.name().equalsIgnoreCase(type)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "km":
                    System.out.print("Enter the maximum kilometers (<): ");
                    int maxKm = scanner.nextInt(); scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getNumberOfKilometer() < maxKm){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "lastcontrol":
                    System.out.print("Enter max control date (yyyy-MM-dd HH:mm:ss): ");
                    String maxCtrlDate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getLastControlDate().compareTo(maxCtrlDate) < 0){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "buildingdate":
                    System.out.print("Enter max building date (yyyy-MM-dd HH:mm:ss): ");
                    String maxBuildDate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getBuildingDate().compareTo(maxBuildDate) < 0){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "color":
                    System.out.print("Enter the color (red, blue, green...): ");
                    String color = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getColor().name().equalsIgnoreCase(color)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;

                //Specific Truck filter
                case "capacity":
                    System.out.print("Enter the minimum load capacity (>): ");
                    double minCap = scanner.nextDouble(); scanner.nextLine();
                    while (temp != null) {
                        Truck t = (Truck) temp.getValue();
                        if (t.getMaxLoadCapacity() > minCap){
                            nextList.addEnd(t);
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "volume":
                    System.out.print("Enter the minimum cargo volume (>): ");
                    double minVol = scanner.nextDouble(); scanner.nextLine();
                    while (temp != null) {
                        Truck t = (Truck) temp.getValue();
                        if (t.getCargoVolume() > minVol){
                            nextList.addEnd(t);
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "axles":
                    System.out.print("Enter the minimum number of axles (>): ");
                    int minAxles = scanner.nextInt(); scanner.nextLine();
                    while (temp != null) {
                        Truck t = (Truck) temp.getValue();
                        if (t.getNumberOfAxles() > minAxles){
                            nextList.addEnd(t);
                        }
                        temp = temp.getNext();
                    }
                    break;

                default:
                    System.out.println("Unknown filter. Please try again.");
                    continue;
            }
            currentList = nextList;
            System.out.println("Filter applied. Vehicles remaining: " + currentList.getLongueur());
        }
    }

    //filter for motorcycle
    public void searchMotorcycleWithFilter(List l) {
        Scanner scanner = new Scanner(System.in);
        List currentList = new List();

        Element_List tempStart = l.getFirst();
        while (tempStart != null) {
            if (tempStart.getValue() instanceof Motorcycle) {
                currentList.addEnd(tempStart.getValue());
            }
            tempStart = tempStart.getNext();
        }

        boolean end = false;
        while (!end) {
            System.out.println("\n--- MOTORCYCLE FILTER MENU ---");
            System.out.println("Filter available:");
            System.out.println("brand");
            System.out.println("model");
            System.out.println("price");
            System.out.println("available");
            System.out.println("plate");
            System.out.println("type");
            System.out.println("km");
            System.out.println("lastcontrol");
            System.out.println("buildingdate");
            System.out.println("color");
            System.out.println("engine: engine displacement");
            System.out.println("sidecar");
            System.out.println("age: minimum age for this Motorcycle");
            System.out.println("Commands available:");
            System.out.println("view: View the result:");
            System.out.println("end");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("end")) {
                System.out.println("\n--- FINAL SEARCH RESULTS ---");
                printMotorcycleList(currentList);
                end = true;
                continue;
            }
            if (choice.equals("view")) { printMotorcycleList(currentList); continue; }

            List nextList = new List();
            Element_List temp = currentList.getFirst();

            switch (choice) {
                // basic vehicle filter
                case "brand":
                    System.out.print("Enter the brand: ");
                    String brand = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getBrand().equalsIgnoreCase(brand)) {
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "model":
                    System.out.print("Enter the model: ");
                    String model = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getModel().equalsIgnoreCase(model)) {
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "price":
                    System.out.print("Enter the maximum price per day (<): ");
                    double maxPrice = scanner.nextDouble(); scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getPricePerDay() < maxPrice){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "available":
                    System.out.print("Is it available? (yes/no): ");
                    boolean avail = scanner.nextLine().equalsIgnoreCase("yes");
                    while (temp != null) {
                        if (temp.getValue().getAvailable() == avail){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "plate":
                    System.out.print("Enter the license plate: ");
                    String plate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getLicensePlate().equalsIgnoreCase(plate)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "type":
                    System.out.print("Enter the type (eco, elec, family, pro): ");
                    String type = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().type.name().equalsIgnoreCase(type)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "km":
                    System.out.print("Enter the maximum kilometers (<): ");
                    int maxKm = scanner.nextInt(); scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getNumberOfKilometer() < maxKm){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "lastcontrol":
                    System.out.print("Enter max control date (yyyy-MM-dd HH:mm:ss): ");
                    String maxCtrlDate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getLastControlDate().compareTo(maxCtrlDate) < 0){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "buildingdate":
                    System.out.print("Enter max building date (yyyy-MM-dd HH:mm:ss): ");
                    String maxBuildDate = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getBuildingDate().compareTo(maxBuildDate) < 0){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "color":
                    System.out.print("Enter the color (red, blue, green...): ");
                    String color = scanner.nextLine();
                    while (temp != null) {
                        if (temp.getValue().getColor().name().equalsIgnoreCase(color)){
                            nextList.addEnd(temp.getValue());
                        }
                        temp = temp.getNext();
                    }
                    break;

                //specific Motorcycle filter
                case "engine":
                    System.out.print("Enter the exact engine displacement: ");
                    int engine = scanner.nextInt(); scanner.nextLine();
                    while (temp != null) {
                        Motorcycle m = (Motorcycle) temp.getValue();
                        if (m.getEngineDisplacement() == engine){
                            nextList.addEnd(m);
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "sidecar":
                    System.out.print("Has sidecar? (yes/no): ");
                    boolean sidecar = scanner.nextLine().equalsIgnoreCase("yes");
                    while (temp != null) {
                        Motorcycle m = (Motorcycle) temp.getValue();
                        if (m.getHasSidecar() == sidecar){
                            nextList.addEnd(m);
                        }
                        temp = temp.getNext();
                    }
                    break;
                case "age":
                    System.out.print("Enter the exact minimum age requirement: ");
                    int age = scanner.nextInt(); scanner.nextLine();
                    while (temp != null) {
                        Motorcycle m = (Motorcycle) temp.getValue();
                        if (m.getMinimumAge() == age){
                            nextList.addEnd(m);
                        }
                        temp = temp.getNext();
                    }
                    break;

                default:
                    System.out.println("Unknown filter. Please try again.");
                    continue;
            }
            currentList = nextList;
            System.out.println("Filter applied. Vehicles remaining: " + currentList.getLongueur());
        }
    }

    //print for Car
    public void printCarList(List l) {
        System.out.println("--- (" + l.getLongueur() + " cars matching) ---");

        if (l.isEmpty()) {
            System.out.println("The list is empty. No cars match your criteria.");
            return;
        }

        Element_List temp = l.getFirst();
        while (temp != null) {
            Vehicle v = temp.getValue();
            System.out.println(v.toString());
            temp = temp.getNext();
        }
        System.out.println("----------------------------------------\n");
    }

    //print for Truck
    public void printTruckList(List l) {
        System.out.println("--- (" + l.getLongueur() + " trucks matching) ---");

        if (l.isEmpty()) {
            System.out.println("The list is empty. No trucks match your criteria.");
            return;
        }

        Element_List temp = l.getFirst();
        while (temp != null) {
            Vehicle v = temp.getValue();
            System.out.println(v.toString());
            temp = temp.getNext();
        }
        System.out.println("----------------------------------------\n");
    }

    //print for Motorcycle
    public void printMotorcycleList(List l) {
        System.out.println("--- (" + l.getLongueur() + " motorcycles matching) ---");

        if (l.isEmpty()) {
            System.out.println("The list is empty. No motorcycles match your criteria.");
            return;
        }

        Element_List temp = l.getFirst();
        while (temp != null) {
            Vehicle v = temp.getValue();
            System.out.println(v.toString());
            temp = temp.getNext();
        }
        System.out.println("----------------------------------------\n");
    }
}