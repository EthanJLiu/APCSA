import stanford.karel.*;

public class CleanStairs extends Karel
{
    
    public void run()
    {
        cleanStairs();
    }
    
    public void cleanStairs() {
        while (frontIsBlocked()) {
            goUpOneStep();
            pickBeeper();
        }
    }
    
    public void goUpOneStep(){
        turnLeft();
        move();
        turnRight();
        move();
    }
    
    public void turnRight() {
        turnLeft();
        turnLeft();
        turnLeft();
    }

}
