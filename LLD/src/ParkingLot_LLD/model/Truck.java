package ParkingLot_LLD.model;

import ParkingLot_LLD.enums.VehicleType;

public class Truck extends Vehicle{
    public Truck(String number) {
        super(number, VehicleType.TRUCK);
    }
}
