public class Floor {
    int floorNumber;
    ExternalButtons upButton, downButton;
    public Floor(int floorNumber, ExternalDispatcher externalDispatcher) {
        this.floorNumber = floorNumber;
        this.upButton = new ExternalButtons(externalDispatcher);
        this.downButton = new ExternalButtons(externalDispatcher);
    }
    public void pressUpButton(){
        upButton.pressButton(floorNumber,Direction.UP);
    }
    public void pressDownButton(){
        downButton.pressButton(floorNumber,Direction.DOWN);
    }

}
