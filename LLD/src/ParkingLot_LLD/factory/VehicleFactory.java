package ParkingLot_LLD.factory;

import ParkingLot_LLD.enums.VehicleType;
import ParkingLot_LLD.model.Bike;
import ParkingLot_LLD.model.Car;
import ParkingLot_LLD.model.Truck;
import ParkingLot_LLD.model.Vehicle;

public class VehicleFactory {
    public static Vehicle create(String number, VehicleType type){
        return switch (type){
            case CAR -> new Car(number);
            case BIKE -> new Bike(number);
            case TRUCK -> new Truck(number);
        };
    }
}
