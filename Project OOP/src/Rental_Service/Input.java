package Rental_Service;

import java.util.Scanner;       //import the input method

public class Input {
    //Input method: Ask the user what he wants to do and return the input value
    public String InputBrand() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the brand: ");
        String temp = input.nextLine();
        return temp;
    }

    public String InputModel() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the model: ");
        String temp = input.nextLine();
        return temp;
    }

    public double InputPrice() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the price per day (in €): ");
        double temp = input.nextDouble();
        input.nextLine();
        return temp;
    }

    public String InputLicensePlate() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the License Plate (ex: AA-999-AA): ");
        String temp = input.nextLine();
        return temp;
    }

    public int InputNumberOfKilometer() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the NumberOfKilometer: ");
        int temp = input.nextInt();
        input.nextLine();
        return temp;
    }

    public String InputLastControlDate() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the date of the last control (yyyy-MM-dd HH:mm:ss): ");
        String temp = input.nextLine();
        return temp;
    }

    public String InputBuildingDate() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the date of the building (yyyy-MM-dd HH:mm:ss): ");
        String temp = input.nextLine();
        return temp;
    }

    public Vehicle.Color InputColor() {
        System.out.println("What is the color?");
        System.out.println("red");
        System.out.println("blue");
        System.out.println("green");
        System.out.println("yellow");
        System.out.println("purple");
        System.out.println("pink");
        System.out.println("brown");
        System.out.println("black");
        System.out.println("white");
        System.out.println("gray");
        Scanner input = new Scanner(System.in);
        switch (input.nextLine()) {
            case "red":
                return Vehicle.Color.RED;
            case "blue":
                return Vehicle.Color.BLUE;
            case "green":
                return Vehicle.Color.GREEN;
            case "yellow":
                return Vehicle.Color.YELLOW;
            case "purple":
                return Vehicle.Color.PURPLE;
            case "pink":
                return Vehicle.Color.PINK;
            case "brown":
                return Vehicle.Color.BROWN;
            case "black":
                return Vehicle.Color.BLACK;
            case "white":
                return Vehicle.Color.WHITE;
            case "gray":
                return Vehicle.Color.GRAY;
            default:
                return Vehicle.Color.DEFAULT;
        }
    }

    public int InputNumberOfDoors() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number of doors: ");
        int temp = input.nextInt();
        input.nextLine();
        return temp;
    }

    public int InputNumberOfSeats() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number of seats: ");
        int temp = input.nextInt();
        input.nextLine();
        return temp;
    }

    public double InputTrunkCapacity() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the trunk capacity (in liter): ");
        double temp = input.nextDouble();
        input.nextLine();
        return temp;
    }

    public boolean InputIsAutomatic() {
        Scanner input = new Scanner(System.in);
        System.out.println("Is the car automatic? (yes/no): ");
        if (input.nextLine().equalsIgnoreCase("yes")) {
            return true;
        } else {
            return false;
        }
    }

    public double InputMaxLoadCapacity() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the max load capacity (in kg): ");
        double temp = input.nextDouble();
        input.nextLine();
        return temp;
    }

    public double InputCargoVolume() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the cargo volume (in liter): ");
        double temp = input.nextDouble();
        input.nextLine();
        return temp;
    }

    public int InputNumberOfAxles() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number of axles: ");
        int temp = input.nextInt();
        input.nextLine();
        return temp;
    }

    public int InputEngineDisplacement() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the engine displacement (in cm³): ");
        int temp = input.nextInt();
        input.nextLine();
        return temp;
    }

    public boolean InputHasSidecar() {
        Scanner input = new Scanner(System.in);
        System.out.println("has a side car? (yes/no): ");
        if (input.nextLine().equalsIgnoreCase("yes")) {
            return true;
        } else {
            return false;
        }
    }

    public int InputMinimumAge() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the minimum age: ");
        int temp = input.nextInt();
        input.nextLine();
        return temp;
    }

    public Vehicle.Type InputType() {
        System.out.println("What is the type?");
        System.out.println("eco: Economy");
        System.out.println("elec: Electric");
        System.out.println("diesel: Diesel");
        System.out.println("gas: Gasoline");
        System.out.println("lpg: Liquified Petroleum Gas");
        System.out.println("family: Family");
        System.out.println("pro: Professional");
        Scanner input = new Scanner(System.in);
        switch (input.nextLine()) {
            case "eco":
                return Vehicle.Type.ECONOMY;
            case "elec":
                return Vehicle.Type.ELECTRIC;
            case "family":
                return Vehicle.Type.FAMILY;
            case "pro":
                return Vehicle.Type.PROFESSIONAL;
            case "diesel":
                return Vehicle.Type.DIESEL;
            case "gas":
                return Vehicle.Type.GASOLINE;
            case "lpg":
                return Vehicle.Type.LPG;
            default:
                return Vehicle.Type.DEFAULT;
        }
    }

    public String InputUser() {
        System.out.println("What do you want to do?");
        System.out.println("add: adding a new vehicle");
        System.out.println("delete: deleting a vehicle");
        System.out.println("rent: renting a vehicle");
        System.out.println("return: returning a vehicle");
        System.out.println("filter: searching a vehicle with filter");
        System.out.println("change: changing a vehicle's information");
        System.out.println("backup: do a backup of the lists");
        System.out.println("recovery: do a recovery of the lists");
        System.out.println("end: ending the program");
        Scanner input = new Scanner(System.in);
        String temp = input.nextLine();
        return temp;
    }

    public String InputAddVehicle() {
        System.out.println("Which type of vehicle do you want to add");
        System.out.println("car");
        System.out.println("truck");
        System.out.println("motorcycle");
        Scanner input = new Scanner(System.in);
        String temp = input.nextLine();
        return temp;
    }

    public String InputDeleteVehicle() {
        System.out.println("Which type of vehicle do you want to delete");
        System.out.println("car");
        System.out.println("truck");
        System.out.println("motorcycle");
        Scanner input = new Scanner(System.in);
        String temp = input.nextLine();
        return temp;
    }

    public String InputSearchVehicle() {
        System.out.println("Which type of vehicle do you want to search");
        System.out.println("car");
        System.out.println("truck");
        System.out.println("motorcycle");
        Scanner input = new Scanner(System.in);
        String temp = input.nextLine();
        return temp;
    }

    public String InputChangeVehicle() {
        System.out.println("Which type of vehicle do you want to change information");
        System.out.println("car");
        System.out.println("truck");
        System.out.println("motorcycle");
        Scanner input = new Scanner(System.in);
        String temp = input.nextLine();
        return temp;
    }

    public String InputChangeCarInformation() {
        System.out.println("Which information do you want to change");
        System.out.println("brand");
        System.out.println("model");
        System.out.println("price");
        System.out.println("licensePlate");
        System.out.println("seats");
        System.out.println("doors");
        System.out.println("trunk");
        System.out.println("Auto");
        System.out.println("type");
        Scanner input = new Scanner(System.in);
        String temp = input.nextLine();
        return temp;
    }

    public String InputChangeTruckInformation() {
        System.out.println("Which information do you want to change");
        System.out.println("brand");
        System.out.println("model");
        System.out.println("price");
        System.out.println("licensePlate");
        System.out.println("capacity");
        System.out.println("volume");
        System.out.println("axles");
        System.out.println("type");
        Scanner input = new Scanner(System.in);
        String temp = input.nextLine();
        return temp;
    }

    public String InputChangeMotorcycleInformation() {
        System.out.println("Which information do you want to change");
        System.out.println("brand");
        System.out.println("model");
        System.out.println("price");
        System.out.println("licensePlate");
        System.out.println("engine");
        System.out.println("sidecar");
        System.out.println("minimum age");
        System.out.println("type");
        Scanner input = new Scanner(System.in);
        String temp = input.nextLine();
        return temp;
    }
}
