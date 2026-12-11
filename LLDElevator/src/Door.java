public class Door {
    private DoorState doorState;
    public Door(){
        this.doorState=DoorState.CLOSED;
    }
    public void openDoor(int id){
        this.doorState=DoorState.OPEN;
    }
    public void closeDoor(int id){
        this.doorState=DoorState.CLOSED;
    }
}
