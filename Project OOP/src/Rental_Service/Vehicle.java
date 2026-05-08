package Rental_Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Vehicle implements Rentable{
    public String brand;
    public String model;
    public double pricePerDay;
    public boolean available;
    public String licensePlate;
    public Vehicle.Type type;
    public int NumberOfKilometer;
    public String LastControlDate;
    public String BuildingDate;
    public Vehicle.Color color;

    //Initialization methods
    public Vehicle(){      //default
        this.brand = "Undefined";
        this.model = "Undefined";
        this.pricePerDay = 0;
        this.available = true;
        this.licensePlate="Undefined";
        this.type = Vehicle.Type.DEFAULT;
        this.NumberOfKilometer= 0;
        this.LastControlDate = "0000-00-00 00:00:00";
        this.BuildingDate="0000-00-00 00:00:00";
        this.color = Color.DEFAULT;
    }

    public Vehicle(String brand, String model, double price, String licensePlate, Vehicle.Type type, int numberOfKilometer, String lastControlDate, String buildingDate, Color color){      //Without the age limit
        this.brand = brand;
        this.model = model;
        this.pricePerDay = price;
        this.available = true;
        this.licensePlate=licensePlate;
        this.type = type;
        this.NumberOfKilometer= numberOfKilometer;
        this.LastControlDate = lastControlDate;
        this.BuildingDate=buildingDate;
        this.color = color;
    }

    //Set methods
    public void setBrand(String brand){
        this.brand = brand;
    }

    public void setModel(String model){
        this.model = model;
    }

    public void setPricePerDay(double price){
        this.pricePerDay = price;
    }

    public void setAvailable(boolean available){
        this.available = available;
    }

    public void setLicensePlate(String plate){
        this.licensePlate = plate;
    }

    public void setNumberOfKilometer(int numberOfKilometer){
        this.NumberOfKilometer= numberOfKilometer;
    }

    public void setLastControlDate(String lastControlDate){
        this.LastControlDate= lastControlDate;
    }

    public void setBuildingDate(String buildingDate){
        this.BuildingDate= buildingDate;
    }

    public void setColor(Vehicle.Color color){
        this.color= color;
    }

    public void setColor(Vehicle.Type type){
        this.type= type;
    }

    //Get methods
    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public double getPricePerDay(){
        return pricePerDay;
    }

    public boolean getAvailable(){
        return available;
    }

    public String getLicensePlate(){
        return licensePlate;
    }

    public int getNumberOfKilometer(){
        return NumberOfKilometer;
    }

    public String getLastControlDate(){
        return LastControlDate;
    }

    public String getBuildingDate(){
        return BuildingDate;
    }

    public Vehicle.Color getColor(){
        return color;
    }

    public Vehicle.Type getType(){
        return type;
    }

    //toString Method
    @Override
    public String toString(){
        return "Brand: " + brand +
                ", Model: " + model +
                ", Price:" + pricePerDay + "€/day" +
                ", available: " + available +
                ", License plate: " + licensePlate +
                ", number of kilometer: " + NumberOfKilometer + "Km" +
                ", Last control: " + LastControlDate +
                ", build date: " + BuildingDate +
                ", color: " + color +
                ", type: " + type;
    }

    //Return Vehicle method
    @Override
    public void ReturnVehicle(){
        Input in = new Input();
        this.NumberOfKilometer = in.InputNumberOfKilometer();
        this.available=true;
    }

    //return Vehicle method
    @Override
    public void RentVehicle() throws UnavailableVehicleException {
        if (!this.available) {
            throw new UnavailableVehicleException("Error: this vehicle is already rented.");
        }
        this.available = false;
    }

    //Nested Enum Type and Color
    public enum Type {
        ECONOMY, SPORT, ELECTRIC, DIESEL, GASOLINE, LPG, FAMILY, PROFESSIONAL, DEFAULT
    }

    public enum Color {
        DEFAULT, RED, BLUE, GREEN, YELLOW, ORANGE, PURPLE, PINK, BROWN, BLACK, WHITE, GRAY
    }
}
