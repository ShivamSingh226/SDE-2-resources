package ParkingLot;

import Entities.ParkingSpot;
import Enums.VehicleType;
import Manager.ParkingSpotManager;

import java.util.HashMap;

public class ParkingLevel {
    private final int level;
    HashMap<VehicleType, ParkingSpotManager> parkingSpotManager;
    public ParkingLevel(int level, HashMap<VehicleType, ParkingSpotManager> parkingSpotManager){
        this.level=level;
        this.parkingSpotManager=parkingSpotManager;
    }
    public boolean hasAvailability(VehicleType vehicleType){
        ParkingSpotManager parkingSpotManager1=parkingSpotManager.get(vehicleType);
        return parkingSpotManager1!=null && parkingSpotManager1.hasFreeSpot();
    }
    public ParkingSpot park(VehicleType vehicleType){
        ParkingSpotManager parkingSpotManager1=parkingSpotManager.get(vehicleType);
        if(parkingSpotManager1==null){
           throw new IllegalArgumentException("No parking Spot found for vehicle type "+vehicleType);

        }
        return parkingSpotManager1.park();
    }
    public void unPark(VehicleType vehicleType, ParkingSpot parkingSpot){
        ParkingSpotManager parkingSpotManager1=parkingSpotManager.get(vehicleType);
        if(parkingSpotManager1!=null){
            parkingSpotManager1.unpark(parkingSpot);
        }
    }
    public int getLevel(){
        return level;
    }

}
