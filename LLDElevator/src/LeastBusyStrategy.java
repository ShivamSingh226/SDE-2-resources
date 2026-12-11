import java.util.List;

public class LeastBusyStrategy implements ElevatorSelectionStrategy{
    @Override
    public ElevatorController selectElevator(List<ElevatorController> elevatorControllers, int FloorNumber, Direction direction) {
        ElevatorController best=null;
        int min_load=Integer.MAX_VALUE;
        for(ElevatorController e:elevatorControllers){
            int load=e.upMinPQ.size()+e.downMaxPQ.size();
            if(load<min_load){
                min_load=load;
                best=e;
            }
        }
        return best;
    }
}
