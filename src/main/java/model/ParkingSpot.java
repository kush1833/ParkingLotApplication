package model;

import java.util.UUID;

public class ParkingSpot {
    private final String id;
    private final SpotType type;

    public ParkingSpot(SpotType type) {
        this.id = UUID.randomUUID().toString();
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public SpotType getType() {
        return type;
    }
}
