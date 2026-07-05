package ParkingLot_LLD.model;

import ParkingLot_LLD.enums.VehicleType;

import java.util.concurrent.atomic.AtomicBoolean;

public class ParkingSpot {
    private final String id;
    private final VehicleType allowedType;


    public ParkingSpot(String id, VehicleType allowedType) {
        this.id = id;
        this.allowedType = allowedType;
    }

    private AtomicBoolean occupied = new AtomicBoolean(false);

    public Boolean tryOccupy(){
        return occupied.compareAndSet(false, true);
    }

    public String getId() {
        return id;
    }

    public VehicleType getAllowedType() {
        return allowedType;
    }

    public AtomicBoolean getOccupied() {
        return occupied;
    }

    public void vacate(){
        occupied.set(false);
    }

    public boolean isOccupied(){
        return occupied.get();
    }
}
