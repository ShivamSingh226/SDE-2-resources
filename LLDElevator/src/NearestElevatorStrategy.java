import java.util.List;

public class NearestElevatorStrategy implements ElevatorSelectionStrategy{
    @Override
    public ElevatorController selectElevator(List<ElevatorController> controllers,int requestFloor,Direction direction){
        ElevatorController best=null;
        int minDistance=Integer.MAX_VALUE;
        for(ElevatorController elevatorController:controllers){
            int nextFloorStoppage=elevatorController.elevatorCar.nextFloorStoppage;
            boolean isSameDirectionCandidate=(direction==elevatorController.elevatorCar.movingDirection) && ((direction==Direction.UP && requestFloor>=nextFloorStoppage)||(direction==Direction.DOWN && requestFloor<=nextFloorStoppage));
            int dist=Math.abs(nextFloorStoppage-requestFloor);
            if(isSameDirectionCandidate && dist<minDistance){
                minDistance=dist;
                best=elevatorController;
            }
        }
        if(best==null){
            for(ElevatorController elevatorController:controllers){
                if(elevatorController.elevatorCar.movingDirection==Direction.IDLE){
                    best=elevatorController;
                    break;
                }
            }
        }
        if(best==null){
            best=controllers.get(0);
            return best;
        }
        return best;
    }
}
