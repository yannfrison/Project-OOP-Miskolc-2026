package Rental_Service;

import java.util.Scanner;

public class Truck extends Vehicle{
    public double maxLoadCapacity;
    public double cargoVolume;
    public int numberOfAxles;
    public Input in = new Input();

    public Truck (){
        super();
        this.maxLoadCapacity = 0;
        this.cargoVolume = 0;
        this.numberOfAxles = 0;
    }

    public Truck (String brand, String model, double price, String licensePlate, Vehicle.Type type,int numberOfKilometer, String lastControlDate, String buildingDate, Vehicle.Color color, double maxLoadCapacity, double cargoVolume, int numberOfAxles){
        super(brand, model, price, licensePlate, type, numberOfKilometer, lastControlDate, buildingDate, color);
        this.maxLoadCapacity = maxLoadCapacity;
        this.cargoVolume = cargoVolume;
        this.numberOfAxles = numberOfAxles;
    }

    //set methods
    public void setMaxLoadCapacity(double maxLoadCapacity){
        this.maxLoadCapacity = maxLoadCapacity;
    }

    public void setCargoVolume(double cargoVolume){
        this.cargoVolume = cargoVolume;
    }

    public void setNumberOfAxles(int numberOfAxles){
        this.numberOfAxles = numberOfAxles;
    }

    //Get methods
    public double getMaxLoadCapacity(){
        return maxLoadCapacity;
    }

    public double getCargoVolume(){
        return cargoVolume;
    }

    public int getNumberOfAxles(){
        return numberOfAxles;
    }

    //toString Method
    @Override
    public String toString(){
        return super.toString() +
                "Load Capacity: "+ maxLoadCapacity + "Ton" +
                "Cargo Volume: "+ cargoVolume + "Liter" +
                "number of Axles: " + numberOfAxles;
    }

    //create a Truck method
    public Vehicle addTruck(){
        Input in = new Input();

        String brand = in.InputBrand();
        String model = in.InputModel();
        double price = in.InputPrice();
        String licensePlate = in.InputLicensePlate();
        double maxcapacity = in.InputMaxLoadCapacity();
        double cargovolume = in.InputCargoVolume();
        int numberaxles = in.InputNumberOfAxles();
        Vehicle.Type type = in.InputType();
        int numberOfKilometer = in.InputNumberOfKilometer();
        String lastControlDate = in.InputLastControlDate();
        String buildingDate = in.InputBuildingDate();
        Vehicle.Color color = in.InputColor();

        return new Truck(brand, model, price, licensePlate, type, numberOfKilometer, lastControlDate, buildingDate, color, maxcapacity, cargovolume, numberaxles);
    }

    //changing Truck's information method
    public void TruckInformationChange(){
        switch(in.InputChangeTruckInformation()){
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
            case "capacity":
                this.maxLoadCapacity = in.InputMaxLoadCapacity();
                break;
            case "volume":
                this.cargoVolume = in.InputCargoVolume();
                break;
            case "axles":
                this.numberOfAxles = in.InputNumberOfAxles();
                break;
            case "type":
                this.type = in.InputType();
                break;
            default:
                break;
        }
    }
}