import stanford.karel.*;

public class DoubleBeepers extends Karel
{

    public void run()
    {
        move();
        doubleBeepers();
        moveBackwards();
    }
    
    public void moveBackwards () {
        turnAround();
        move();
        turnAround();
    }
    
    public void doubleBeepers() {
        makePileTwiceAsBigNextDoor();
        movePileInFrontBack();
    }
    public void makePileTwiceAsBigNextDoor() {
        while(beepersPresent()) {
            pickBeeper();
            move();
            putBeeper();
            putBeeper();
            moveBackwards();
        }
    }
    
    public void movePileInFrontBack() {
        move();
        while(beepersPresent()) {
            pickBeeper();
            moveBackwards();
            putBeeper();
            move();
        }
        moveBackwards();
    }
    
    public void turnAround(){
        turnLeft();
        turnLeft();
    }
}
