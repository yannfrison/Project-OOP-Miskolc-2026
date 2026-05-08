package Rental_Service;

public interface Rentable{
    public abstract void ReturnVehicle();
    public abstract void RentVehicle() throws UnavailableVehicleException;
}
