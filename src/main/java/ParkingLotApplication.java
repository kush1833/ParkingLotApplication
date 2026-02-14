import model.ParkingSpot;
import model.SpotType;
import service.HourlyPricingStrategy;
import service.ParkingLotOrchestrator;

import java.util.ArrayList;
import java.util.List;

public class ParkingLotApplication {
    public static void main(String[] args) {
        List<ParkingSpot> parkingSpots = new ArrayList<>();
        //3 motorcycle
        //4 cars
        //2 suv
        for(int i = 1; i <= 9; i++) {
            if(i <= 3) {
                parkingSpots.add(new ParkingSpot(SpotType.MOTORCYCLE));
            } else if(i <= 7) {
                parkingSpots.add(new ParkingSpot(SpotType.CAR));
            } else {
                parkingSpots.add(new ParkingSpot(SpotType.SUV));
            }
        }
        ParkingLotOrchestrator orchestrator = new ParkingLotOrchestrator(parkingSpots,
                1000,
                new HourlyPricingStrategy());

    }
}
