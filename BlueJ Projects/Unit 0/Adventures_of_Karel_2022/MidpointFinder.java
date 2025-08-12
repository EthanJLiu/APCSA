import stanford.karel.*;

public class MidpointFinder extends Karel
{

    public void run()
    {
        layOutBeepers();
        findMidPoint();
        moveBackwards();
    }
    
    public void layOutBeepers() {
        move();
        while(noBeepersPresent() && frontIsClear()) {
            putBeeper();
            move();
        }
        turnAround();
        move();
    }
    
    public void findMidPoint() {
        while(beepersPresent()){
            pickUpEndingBeeper();
        }
    }
    
    public void pickUpEndingBeeper() {
        while(beepersPresent()) {
            move();
        }
        moveBackwards();;
        if (beepersPresent()) {
            pickBeeper();
        }
        turnAround();
        move();
    }
    
    public void moveBackwards () {
        turnAround();
        move();
        turnAround();
    }
    
    public void turnAround() {
        turnLeft();
        turnLeft();
    }
}
