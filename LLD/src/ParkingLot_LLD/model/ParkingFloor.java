package ParkingLot_LLD.model;

import ParkingLot_LLD.enums.VehicleType;

import java.util.HashMap;
import java.util.Map;

public class ParkingFloor {
    private final String id;
    private final Map<String, ParkingSpot> spots = new HashMap<>();

    public ParkingFloor(String id) {
        this.id = id;
    }

    public void addSpot(ParkingSpot spot){
        spots.put(spot.getId(), spot);
    }

    public ParkingSpot finaAvailableSpot(VehicleType vehicleType){
        for(ParkingSpot spot: spots.values()){
            if(spot.getAllowedType() == vehicleType && spot.tryOccupy()){
                return spot;
            }
        }
        return null;
    }
}
