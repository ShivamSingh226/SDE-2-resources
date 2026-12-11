public class ExternalButtons {
    private final ExternalDispatcher externalDispatcher;
    public ExternalButtons(ExternalDispatcher externalDispatcher){
        this.externalDispatcher = externalDispatcher;
    }
    public void pressButton(int floor, Direction direction){
        externalDispatcher.submitExternalRequest(floor, direction);
    }

}
