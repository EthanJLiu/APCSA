import stanford.karel.*;

public class RepairQuad extends Karel
{

    public void run()
    {
        while(frontIsClear()) {
            repairColumn();
            moveToNextColumn();
        }
        repairColumn();
    }
    
    public void repairColumn(){
        ascendColumnReplacingMissingBeepers();
        turnAround();
        descendColumn();
    }
    
    public void moveToNextColumn() {
        for(int i = 0; i<4; i++) {
            move();
        }
    }
    
    public void ascendColumnReplacingMissingBeepers() {
        turnLeft();
        while (frontIsClear()) {
            checkForBeeper();
            move();
        }
        checkForBeeper();
    }
    
    public void checkForBeeper(){
        if (noBeepersPresent()) {
            putBeeper();
        }
    }
    
    public void descendColumn() {
        while(frontIsClear()){
            move();
        }
        turnLeft();
    }
    
    public void turnAround(){
        turnLeft();
        turnLeft();
    }
}
