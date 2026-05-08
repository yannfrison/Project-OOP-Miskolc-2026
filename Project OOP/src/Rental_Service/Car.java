package Rental_Service;

import java.util.Scanner;

public class Car extends Vehicle{
    public int numberOfDoors;
    public int numberOfSeats;
    public double trunkCapacity;
    public boolean isAutomatic;
    public Input in = new Input();

    public Car(){
        super();
        this.numberOfDoors= 0;
        this.numberOfSeats= 0;
        this.trunkCapacity= 0;
        this.isAutomatic= false;
    }

    public Car(String brand, String model, double price, String licensePlate, Vehicle.Type type, int numberOfKilometer, String lastControlDate, String buildingDate, Vehicle.Color color, int numberOfSeats, int numberOfDoors, double trunkCapacity, boolean isAutomatic){
        super(brand, model, price, licensePlate, type, numberOfKilometer,  lastControlDate, buildingDate, color);
        this.numberOfDoors= numberOfDoors;
        this.numberOfSeats= numberOfSeats;
        this.trunkCapacity= trunkCapacity;
        this.isAutomatic= isAutomatic;
    }

    //Set methods
    public void setNumberOfDoors(int numberOfDoors){
        this.numberOfDoors = numberOfDoors;
    }

    public void setNumberOfSeats(int numberOfSeats){
        this.numberOfSeats = numberOfSeats;
    }

    public void setTrunkCapacity(double trunkCapacity){
        this.trunkCapacity = trunkCapacity;
    }

    public void setIsAutomatic(boolean isAutomatic){
        this.isAutomatic = isAutomatic;
    }

    //Get methods
    public int getNumberOfDoors(){
        return numberOfDoors;
    }

    public int getNumberOfSeats(){
        return numberOfSeats;
    }

    public double getTrunkCapacity(){
        return trunkCapacity;
    }

    public boolean getIsAutomatic(){
        return isAutomatic;
    }

    //toString Method
    @Override
    public String toString(){
        return super.toString() +
                "Number of Doors: "+ numberOfDoors +
                "Number of Seats: "+ numberOfSeats +
                "Trunk Capacity: " + trunkCapacity + "liter" +
                "is a Automatic Car: " + isAutomatic;
    }

    //create a Car method
    public Vehicle addCar(){
        Input in = new Input();

        String brand = in.InputBrand();
        String model = in.InputModel();
        double price = in.InputPrice();
        String licensePlate = in.InputLicensePlate();
        int seats = in.InputNumberOfSeats();
        int doors = in.InputNumberOfDoors();
        double trunk = in.InputTrunkCapacity();
        boolean isAuto = in.InputIsAutomatic();
        Vehicle.Type type = in.InputType();
        int numberOfKilometer = in.InputNumberOfKilometer();
        String lastControlDate = in.InputLastControlDate();
        String buildingDate = in.InputBuildingDate();
        Vehicle.Color color = in.InputColor();

        return new Car(brand, model, price, licensePlate, type, numberOfKilometer, lastControlDate, buildingDate, color, seats, doors, trunk, isAuto);
    }

    //changing car's information method
    public void CarInformationChange(){
        switch(in.InputChangeCarInformation()){
            case "brand":
                this.brand = in.InputBrand();
                break;
            case "model":
                this.model = in.InputModel();
                break;
            case "price":
                this.pricePerDay = in.InputPrice();
                break;
            case "licensePlate":
                this.licensePlate = in.InputLicensePlate();
                break;
            case "seats":
                this.numberOfSeats = in.InputNumberOfSeats();
                break;
            case "doors":
                this.numberOfDoors = in.InputNumberOfDoors();
                break;
            case "trunk":
                this.trunkCapacity = in.InputTrunkCapacity();
                break;
            case "Auto":
                this.isAutomatic = in.InputIsAutomatic();
                break;
            case "type":
                this.type = in.InputType();
                break;
            default:
                break;
        }
    }
}
