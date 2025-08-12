import stanford.karel.*;

public class FeedDog extends Karel
{

    public void run()
    {
        twoMove();
        turnLeft();
        move();
        turnRight();
        move();
        turnLeft();
        twoMove();
        turnRight();
        twoMove();
        turnRight();
        move();
        putBeeper();
        turnAround();
        move();
        turnLeft();
        twoMove();
        turnLeft();
        twoMove();
        turnRight();
        threeMove();
        turnLeft();
        move();
        turnLeft();
    }
    
    public void turnRight() {
        turnLeft();
        turnLeft();
        turnLeft();
    }
    
    public void turnAround() {
        turnLeft();
        turnLeft();
    }
    public void twoMove () {
        move();
        move();
    }
    public void threeMove() {
        move();
        move();
        move();
    }
}
