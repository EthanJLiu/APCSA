import stanford.karel.*;

public class MountainClimber extends Karel
{

    public void run()
    {
        moveToWall();
        scaleMountain();
        moveToWall();
    }
    
    public void moveToWall() {
        while (frontIsClear()) {
            move();
        }
    }
    public void scaleMountain(){
        ascendMountain();
        putBeeper();
        descendMountain();
    }
    
    public void ascendMountain() {
        while (frontIsBlocked()) {
            goUpOneStep();
        }
    }
    
    public void goUpOneStep() {
        turnLeft();
        move();
        turnRight();
        move();
    }
    
    public void descendMountain() {
        move();
        while(rightIsClear()) {
            goDownOneStep();
        }
    }
    
    public void goDownOneStep() {
        turnRight();
        move();
        turnLeft();
        move();
    }
    
    public void turnRight() {
        turnLeft();
        turnLeft();
        turnLeft();
    }
}
