package service;

import java.time.Instant;

public class HourlyPricingStrategy implements PricingStrategy {
    @Override
    public long calculateTotalCost(Instant issueTime, long costPerUnit) {
        Instant currentInstant = Instant.now();
        long elapsedTimeDuration = currentInstant.getEpochSecond() - issueTime.getEpochSecond();
        double hours = Math.ceil(elapsedTimeDuration/3600.0);
        return (long) (costPerUnit * hours);
    }
}
