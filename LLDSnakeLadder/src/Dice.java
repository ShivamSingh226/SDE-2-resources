import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    Dice(){

    }
    public int getNumFromThrow(){
        return ThreadLocalRandom.current().nextInt(1,7);
    }
}
