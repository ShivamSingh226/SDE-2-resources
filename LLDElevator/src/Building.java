import java.util.ArrayList;
import java.util.List;

public class Building {
    List<Floor> floorList=new ArrayList<>();
    public Building(int totalFloors,ExternalDispatcher externalDispatcher) {
        for(int i=1;i<=totalFloors;i++) {
            floorList.add(new Floor(i,externalDispatcher));
        }
    }

    public List<Floor> getFloorList() {
        return floorList;
    }
    public Floor getFloor(int floorNumber) {
        return floorList.get(floorNumber-1);
    }
    public void setFloorList(List<Floor> floorList) {
        this.floorList = floorList;
    }
    public void addFloor(Floor floor) {
        this.floorList.add(floor);
    }
    public void removeFloor(Floor floor) {
        this.floorList.remove(floor);
    }
}
