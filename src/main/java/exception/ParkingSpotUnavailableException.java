package exception;

public class ParkingSpotUnavailableException extends Exception {
    public ParkingSpotUnavailableException(String errorMessage) {
        super(errorMessage);
    }
}
