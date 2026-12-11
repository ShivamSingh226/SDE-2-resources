import java.util.concurrent.PriorityBlockingQueue;

public class ElevatorController implements Runnable{

    PriorityBlockingQueue<Integer>upMinPQ;
    PriorityBlockingQueue<Integer>downMaxPQ;
    ElevatorCar elevatorCar;
    private final Object monitor = new Object();
    public ElevatorController(ElevatorCar elevatorCar){
        this.elevatorCar = elevatorCar;
        upMinPQ = new PriorityBlockingQueue<>();
        downMaxPQ = new PriorityBlockingQueue<>(10,(a,b)->b-a);
    }
    public void submitRequest(int floorNumber){
        enqueueRequest(floorNumber);
    }
    public void enqueueRequest(int floorNumber){
        System.out.println("The floor choosen to go is: "+floorNumber);
        if(floorNumber==elevatorCar.nextFloorStoppage){
            return;
        }
        if(floorNumber>=elevatorCar.nextFloorStoppage){
            if(!upMinPQ.contains(floorNumber)){
                upMinPQ.offer(floorNumber);
            }
        }else{
            if(!downMaxPQ.contains(floorNumber)){
                downMaxPQ.offer(floorNumber);
            }
        }
        synchronized (monitor){
            monitor.notify();
        }

    }
    @Override
    public void run() {
        controlElevator();
    }
    public void controlElevator(){
        while(true){

            synchronized (monitor) {
                while (upMinPQ.isEmpty() && downMaxPQ.isEmpty()) {
                    try {
                        System.out.println("elevator:" + elevatorCar.id + " is IDLE");
                        elevatorCar.movingDirection = Direction.IDLE;
                        monitor.wait(); // sleep until request arrives
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
                while (!upMinPQ.isEmpty()) {
                    int floor = upMinPQ.poll();
                    System.out.println("Serving floor: " + floor + " by elevator:" + elevatorCar.id + " currentFloor: " + elevatorCar.currentFloor);
                    elevatorCar.moveElevator(floor);
                }
                while (!downMaxPQ.isEmpty()) {
                    int floor = downMaxPQ.poll();
                    System.out.println("Serving floor: "+ floor+ " by elevator:"+ elevatorCar.id + " currentFloor: " + elevatorCar.currentFloor);
                    elevatorCar.moveElevator(floor);
                }

        }
    }
}
