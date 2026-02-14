package model;

import java.time.Instant;
import java.util.UUID;

public class Ticket {
    private final String id;
    private final String parkingSpotId;
    private final Instant issueTime;

    public Ticket(String parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
        this.id = UUID.randomUUID().toString();
        this.issueTime = Instant.now();
    }

    public String getId() {
        return id;
    }

    public String getParkingSpotId() {
        return parkingSpotId;
    }

    public Instant getIssueTime() {
        return issueTime;
    }
}
