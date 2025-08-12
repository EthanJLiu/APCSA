import stanford.karel.*;

public class CollectNewspaper extends Karel
{

    public void run()
    {
        turnRight();
        move();
        turnLeft();
        move();
        move();
        move();
        pickBeeper();
        turnAround();
        move();
        move();
        move();
        turnRight();
        move();
        turnRight();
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
}
