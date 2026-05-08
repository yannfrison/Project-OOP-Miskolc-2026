package Rental_Service;

import java.util.Scanner;

public class Motorcycle extends Vehicle{
    public int engineDisplacement;
    public boolean hasSidecar;
    public int minimumAge;
    public Input in = new Input();

    public Motorcycle(){
        super();
        int engineDisplacement = 0;
        boolean hasSidecar = false;
        int minimumAge = 0;
    }

    public Motorcycle(String brand, String model, double price, String licensePlate, Vehicle.Type type, int numberOfKilometer, String lastControlDate, String buildingDate, Vehicle.Color color, int engineDisplacement, boolean hasSidecar, int minimumAge){
        super(brand, model, price, licensePlate, type, numberOfKilometer, lastControlDate, buildingDate, color);
        this.engineDisplacement = engineDisplacement ;
        this.hasSidecar = hasSidecar;
        this.minimumAge = minimumAge;
    }

    //set methods
    public void setEngineDisplacement(int engineDisplacement){
        this.engineDisplacement = engineDisplacement;
    }

    public void setHasSidecar(boolean hasSidecar){
        this.hasSidecar = hasSidecar;
    }

    public void setMinimumAge(int minimumAge){
        this.minimumAge = minimumAge;
    }

    //Get methods
    public int getEngineDisplacement(){
        return engineDisplacement;
    }

    public boolean getHasSidecar(){
        return hasSidecar;
    }

    public int getMinimumAge(){
        return minimumAge;
    }

    //toString Method
    @Override
    public String toString(){
        return super.toString() +
                "Engine Displacement: "+ engineDisplacement + "cm³" +
                "Have a SideCar: "+ hasSidecar +
                "Minimum age of this Motorcycle: " + minimumAge + "Years old";
    }

    //create a Truck method
    public Vehicle addMotorcycle(){
        Input in = new Input();

        String brand = in.InputBrand();
        String model = in.InputModel();
        double price = in.InputPrice();
        String licensePlate = in.InputLicensePlate();
        int engineDisplacement = in.InputEngineDisplacement();
        boolean hasSidecar = in.InputHasSidecar();
        int minimumAge = in.InputMinimumAge();
        Vehicle.Type type = in.InputType();
        int numberOfKilometer = in.InputNumberOfKilometer();
        String lastControlDate = in.InputLastControlDate();
        String buildingDate = in.InputBuildingDate();
        Vehicle.Color color = in.InputColor();

        return new Motorcycle(brand, model, price, licensePlate,type, numberOfKilometer, lastControlDate, buildingDate, color, engineDisplacement, hasSidecar, minimumAge);
    }

    //changing Motorcycle's information method
    public void MotorcycleInformationChange(){
        switch(in.InputChangeMotorcycleInformation()){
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
            case "engine":
                this.engineDisplacement = in.InputEngineDisplacement();
                break;
            case "sidecar":
                this.hasSidecar = in.InputHasSidecar();
                break;
            case "minimum age":
                this.minimumAge = in.InputMinimumAge();
                break;
            case "type":
                this.type = in.InputType();
                break;
            default:
                break;
        }
    }
}
