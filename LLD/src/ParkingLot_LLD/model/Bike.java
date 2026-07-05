package ParkingLot_LLD.model;

import ParkingLot_LLD.enums.VehicleType;

public class Bike extends Vehicle{
    public Bike(String number) {
        super(number, VehicleType.BIKE);
    }
}
