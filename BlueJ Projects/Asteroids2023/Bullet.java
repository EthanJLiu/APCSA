import java.awt.Color;

public class Bullet extends GVectorPolygon
{
    private int numTurns;
    
    private static final int MAXTURNS=100;
    
    public Bullet(int windowWidth, int windowHeight)
    {
       // complete this in version 0.5
       super(windowWidth,windowHeight);
       addVertex(1,1);
       addVertex(1,-1);
       addVertex(-1,1);
       addVertex(-1,-1);
    }
    
    // complete this in version 0.5
    public boolean stillMoving() {
        return numTurns <= MAXTURNS;
    }
    
    @Override
    public void updatePosition() {
        numTurns++;
        super.updatePosition();
    }

}
