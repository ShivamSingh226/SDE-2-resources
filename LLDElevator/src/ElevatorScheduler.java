import java.util.List;

public class ElevatorScheduler {
    private final List<ElevatorController> controllers;
    private ElevatorSelectionStrategy selectionStrategy;
    public ElevatorScheduler(List<ElevatorController> controllers,ElevatorSelectionStrategy selectionStrategy){
        this.controllers = controllers;
        this.selectionStrategy = selectionStrategy;
    }

    public List<ElevatorController> getControllers() {
        return controllers;
    }

    public ElevatorSelectionStrategy getSelectionStrategy() {
        return selectionStrategy;
    }

    public void setSelectionStrategy(ElevatorSelectionStrategy selectionStrategy) {
        this.selectionStrategy = selectionStrategy;
    }
    public ElevatorController assignElevator(int floor, Direction direction){
        return selectionStrategy.selectElevator(controllers, floor, direction);
    }
}
