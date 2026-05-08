package Rental_Service;

public class UnavailableVehicleException extends Exception {
    public UnavailableVehicleException() {
        super();
    }
    public UnavailableVehicleException(String message) {
        super(message);
    }
}
