public class InternalDispatcher {
    private static InternalDispatcher INSTANCE=new InternalDispatcher();
    private InternalDispatcher(){}
    public static InternalDispatcher getInstance(){
        return INSTANCE;
    }

    public void submitRequest(int destinationFloor,ElevatorController elevatorController){
        elevatorController.submitRequest(destinationFloor);
    }
}
