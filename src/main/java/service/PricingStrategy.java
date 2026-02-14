package service;

import java.time.Instant;

public interface PricingStrategy {
    long calculateTotalCost(Instant issueTime, long costPerUnit);
}
