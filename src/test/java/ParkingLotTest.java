import exception.InvalidTicketException;
import exception.ParkingSpotUnavailableException;
import model.ParkingSpot;
import model.SpotType;
import model.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.HourlyPricingStrategy;
import service.ParkingLotOrchestrator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingLotTest {
    private ParkingLotOrchestrator orchestrator;

    @BeforeEach
    public void setup() {
        List<ParkingSpot> parkingSpots = new ArrayList<>();
        // 3 motorcycle, 4 cars, 2 suv
        for (int i = 1; i <= 9; i++) {
            if (i <= 3) {
                parkingSpots.add(new ParkingSpot(SpotType.MOTORCYCLE));
            } else if (i <= 7) {
                parkingSpots.add(new ParkingSpot(SpotType.CAR));
            } else {
                parkingSpots.add(new ParkingSpot(SpotType.SUV));
            }
        }
        orchestrator = new ParkingLotOrchestrator(parkingSpots, 1000, new HourlyPricingStrategy());
    }

    @Test
    public void testHappyPath() throws Exception {
        String motorcycle1 = orchestrator.enter(VehicleType.MOTORCYCLE);
        String motorcycle2 = orchestrator.enter(VehicleType.MOTORCYCLE);
        String car = orchestrator.enter(VehicleType.CAR);
        String suv = orchestrator.enter(VehicleType.SUV);

        Thread.sleep(1000); // Simulate 1 second of parking time

        long motorcycle1Cost = orchestrator.exit(motorcycle1);
        long motorcycle2Cost = orchestrator.exit(motorcycle2);
        long carCost = orchestrator.exit(car);
        long suvCost = orchestrator.exit(suv);

        assertEquals(1000, motorcycle1Cost);
        assertEquals(1000, motorcycle2Cost);
        assertEquals(1000, carCost);
        assertEquals(1000, suvCost);
    }

    @Test
    public void testSuvOverCapacity() throws Exception {
        orchestrator.enter(VehicleType.SUV);
        orchestrator.enter(VehicleType.SUV);

        assertThrows(ParkingSpotUnavailableException.class, () -> orchestrator.enter(VehicleType.SUV));
    }

    @Test
    public void testSuvReentryAfterExit() throws Exception {
        String suv1 = orchestrator.enter(VehicleType.SUV);
        String suv2 = orchestrator.enter(VehicleType.SUV);

        orchestrator.exit(suv1);

        assertDoesNotThrow(() -> orchestrator.enter(VehicleType.SUV));
    }

    @Test
    public void testInvalidTicket() {
        assertThrows(InvalidTicketException.class, () -> orchestrator.exit("INVALID_TICKET_ID"));
    }

    @Test
    public void testDoubleExitWithSameTicket() throws Exception {
        String car = orchestrator.enter(VehicleType.CAR);

        orchestrator.exit(car);

        assertThrows(InvalidTicketException.class, () -> orchestrator.exit(car));
    }
}