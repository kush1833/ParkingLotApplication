# Parking Lot LLD

## Overview

### What is a Parking Lot System?
A parking lot system manages vehicle parking across multiple spots.
- When a vehicle enters, the system assigns an available spot matching the vehicle type and issues a ticket.
- When the vehicle exits, the system calculates the parking fee based on time spent and frees up the spot for the next customer.

---

## Requirements

1. **System supports three vehicle types:** Motorcycle, Car, Large Vehicle.
2. **Vehicle Entry:**
    - System automatically assigns an available compatible spot.
    - System issues a ticket at entry.
3. **Vehicle Exit:**
    - User provides ticket ID.
    - System validates the ticket.
    - Calculates fee based on time spent (hourly, rounded up).
    - Frees the spot for next use.
4. **Pricing:** Hourly with the same rate for all vehicles.
5. **Rejections:**
    - System rejects entry if no compatible spot is available.
    - System rejects exit if the ticket is invalid or already used.

### Out of Scope:
- Payment processing.
- Physical gate hardware.
- Security cameras or monitoring.
- UI/display systems.
- Reservations or pre-booking.

---

## Core Entities

### 1. ParkingSpot
- **States:**
    - `id`
    - `type` (motorcycle, car, suv)
- **Methods:**
    - `getType()`
    - `getId()`

### 2. Ticket
- **States:**
    - `id`
    - `parkingSpotId`
    - `timeOfIssue`
- **Methods:**
    - `getId()`
    - `getParkingSpotId()`
    - `getIssueTime()`

### 3. ParkingLotApplication
- **States:**
    - List of ParkingSpots.
    - IssuedTickets.
    - Set of Allotted parking spots.
    - Price per second.
- **Methods:**
    - `entry(vehicle type)`
    - `exit(ticket)`