public class ExternalDispatcher {
    public ElevatorScheduler scheduler;
    public ExternalDispatcher(ElevatorScheduler scheduler){
        this.scheduler = scheduler;
    }


    public void submitExternalRequest(int floorNumber, Direction direction){
        ElevatorController elevatorController=scheduler.assignElevator(floorNumber, direction);
        elevatorController.submitRequest(floorNumber);
    }
}
