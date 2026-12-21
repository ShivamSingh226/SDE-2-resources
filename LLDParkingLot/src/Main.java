import Entities.ParkingSpot;
import Entities.Ticket;
import Entities.Vehicle;
import Enums.VehicleType;
import LookupStrategy.ParkingSpotLookupStrategy;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import LookupStrategy.RandomLookupStrategy;
import Manager.FourWheelerSpotManager;
import Manager.ParkingSpotManager;
import Manager.TwoWheelerSpotManager;
import ParkingLot.ParkingLevel;
import ParkingLot.ParkingLot;
import ParkingLot.EntryGate;
import ParkingLot.Building;
import Payment.CashPayment;
import Payment.UPIPayment;
import pricing.CostComputation;
import pricing.FixedPricingStrategy;
import ParkingLot.ExitGate;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    ParkingSpotLookupStrategy parkingSpotLookupStrategy=new RandomLookupStrategy();
    HashMap<VehicleType, ParkingSpotManager> l1SpotManager=new HashMap<>();
    List<ParkingSpot> fourwheelerparkingSpotList=new ArrayList<>();
    fourwheelerparkingSpotList.add(new ParkingSpot("L1-S4"));
    fourwheelerparkingSpotList.add(new ParkingSpot("L1-S8"));
    List<ParkingSpot> twowheelerparkingSpotList=new ArrayList<>();
    twowheelerparkingSpotList.add(new ParkingSpot("L1-S2"));
    twowheelerparkingSpotList.add(new ParkingSpot("L1-S3"));
    l1SpotManager.put(VehicleType.FOUR_WHEELER,new FourWheelerSpotManager(fourwheelerparkingSpotList,parkingSpotLookupStrategy));
    l1SpotManager.put(VehicleType.TWO_WHEELER,new TwoWheelerSpotManager(twowheelerparkingSpotList,parkingSpotLookupStrategy));
    ParkingLevel parkingLevel1=new ParkingLevel(1,l1SpotManager);


    HashMap<VehicleType, ParkingSpotManager> l2SpotManager=new HashMap<>();
    List<ParkingSpot> fourwheelerparkingSpotList2=new ArrayList<>();
    fourwheelerparkingSpotList.add(new ParkingSpot("L2-S4"));
    fourwheelerparkingSpotList.add(new ParkingSpot("L2-S8"));
    List<ParkingSpot> twowheelerparkingSpotList2=new ArrayList<>();
    twowheelerparkingSpotList.add(new ParkingSpot("L2-S3"));
    twowheelerparkingSpotList.add(new ParkingSpot("L2-S2"));
    ParkingLevel parkingLevel2=new ParkingLevel(2,l2SpotManager);
    l2SpotManager.put(VehicleType.TWO_WHEELER,new TwoWheelerSpotManager(twowheelerparkingSpotList2,parkingSpotLookupStrategy));
    l2SpotManager.put(VehicleType.FOUR_WHEELER,new FourWheelerSpotManager(fourwheelerparkingSpotList,parkingSpotLookupStrategy));

    Building building=new Building(List.of(parkingLevel1,parkingLevel2),new CostComputation(new FixedPricingStrategy()));
    ExitGate exitGate=new ExitGate(new CostComputation(new FixedPricingStrategy()));
    ParkingLot parkingLot=new ParkingLot(building,new EntryGate(),exitGate);
    Vehicle bike = new Vehicle("BIKE-101", VehicleType.TWO_WHEELER);
    Vehicle car = new Vehicle("CAR-201", VehicleType.FOUR_WHEELER);

    Ticket t1 = parkingLot.vehicleArrives(bike);
    Ticket t2 = parkingLot.vehicleArrives(car);

    parkingLot.vehicleExits(t1, new CashPayment());
    parkingLot.vehicleExits(t2, new UPIPayment());





}
