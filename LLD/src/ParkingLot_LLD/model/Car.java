package ParkingLot_LLD.model;

import ParkingLot_LLD.enums.VehicleType;

public class Car extends Vehicle{
    public Car(String number) {
        super(number, VehicleType.CAR);
    }
}
