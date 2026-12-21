package Entities;

import Enums.VehicleType;

public class Vehicle {
    String vehicleId;
    VehicleType vehicleType;
    public Vehicle(String vehicleId, VehicleType vehicleType){
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}
