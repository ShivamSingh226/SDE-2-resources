import java.util.List;

public interface ElevatorSelectionStrategy {
public ElevatorController selectElevator(List<ElevatorController> elevatorControllers,int FloorNumber,Direction direction);
}
