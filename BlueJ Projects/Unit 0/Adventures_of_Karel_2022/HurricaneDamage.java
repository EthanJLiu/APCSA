import stanford.karel.*;

public class HurricaneDamage extends Karel
{

    public void run()
    {
        while (frontIsClear()) {
            if (beepersPresent()) {
                pickBeeper();
                buildHouse();
                leaveHouse();
            } else {
                move();
            } 
        }
    }
    
    public void buildHouse() {
        move();
        turnLeft();
        buildColumn();
        turnLeft();
        move();
        turnLeft();
        buildColumn();
        turnRight();
        move();
        turnRight();
        buildColumn();
    }
    public void turnRight() {
        turnLeft();
        turnLeft();
        turnLeft();
    }
    
    public void buildColumn() {
        
        for (int i = 0; i<3; i ++) {
            putBeeper();
            move();
        }
        
    }
    
    public void leaveHouse(){
        turnAround();
        move();
        move();
        move();
        turnLeft();
        move();
        move();
        if(frontIsClear()) {
            move();
        }
    }
    public void turnAround(){
        turnLeft();
        turnLeft();
    }
}
