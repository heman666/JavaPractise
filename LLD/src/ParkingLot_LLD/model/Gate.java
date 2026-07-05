package ParkingLot_LLD.model;

import ParkingLot_LLD.enums.GateType;

public abstract class Gate {
    private final String id;

    public Gate(String id) {
        this.id = id;
    }

    public abstract GateType getType();
}
