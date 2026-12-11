public class InternalButtons {
    private final ElevatorController elevatorController;
    public InternalButtons(ElevatorController elevatorController) {
        this.elevatorController = elevatorController;
    }
    public void pressButton(int destinationFloor){
        InternalDispatcher.getInstance().submitRequest(destinationFloor,elevatorController);
    }
}
