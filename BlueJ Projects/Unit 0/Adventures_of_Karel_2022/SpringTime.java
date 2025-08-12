import stanford.karel.*;

public class SpringTime extends Karel
{

    public void run()
    {
        for (int i = 0; i<5; i++) {
            findTree();
            climbTree();
            makeBloom();
            descendTree();
        }
        
    }
    
    public void findTree() {
        while(frontIsClear()) {
            move();
        }
    }
    public void climbTree() {
        turnLeft();
        while (rightIsBlocked()) {
            move();
        }
    }
    
    public void makeBloom() {
        putBeeper();
        move();
        putBeeper();
        turnRight();
        move();
        putBeeper();
        turnRight();
        move();
        putBeeper();
    }
    
    public void descendTree() {
        while(frontIsClear()) {
            move();
        }
        turnLeft();
    }
    
    public void turnRight() {
        turnLeft();
        turnLeft();
        turnLeft();
    }
}
