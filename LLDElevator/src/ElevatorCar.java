public class ElevatorCar {
    int id;
    int currentFloor;
    int nextFloorStoppage;
    Direction movingDirection;
    Door door;
    public ElevatorCar(int id){
        this.id = id;
        this.currentFloor = 0;
        this.nextFloorStoppage = 0;
        this.movingDirection = Direction.IDLE;
        this.door = new Door();
    }
    public void Display(){
        System.out.println("The elevator "+id+ " at current floor "+currentFloor+ " is going to "+nextFloorStoppage);
    }
    public void moveElevator(int destinationfloor){
        this.nextFloorStoppage = destinationfloor;
        if(this.currentFloor == destinationfloor){
            door.openDoor(id);
            return;
        }

        int startFloor=this.currentFloor;
        door.closeDoor(id);
        if(nextFloorStoppage>=currentFloor){
            movingDirection=Direction.UP;
            Display();
            for(int i=startFloor+1;i<=destinationfloor;i++){
                try{
                    Thread.sleep(10);
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
                setCurrentFloor(i);
                Display();
            }
        }else{
            movingDirection=Direction.DOWN;
            Display();
            for(int i=startFloor-1;i>=destinationfloor;i--){
                try{
                    Thread.sleep(10);
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
                setCurrentFloor(i);
                Display();
            }
        }
        door.openDoor(id);


    }
    public void setCurrentFloor(int floor){
        this.currentFloor=floor;

    }

}
