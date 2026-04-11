package ParkingLot.model;

import ParkingLot.Enum.VehicleType;

public class Vehicle {
    private String vehicleNo;
    private VehicleType vehicleType;

    public Vehicle(String vehicleNo, VehicleType vehicleType) {
        this.vehicleNo=vehicleNo;
        this.vehicleType=vehicleType;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
