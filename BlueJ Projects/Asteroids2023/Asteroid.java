import acm.graphics.*;
import java.awt.Color;

public class Asteroid extends GVectorPolygon
{
    private double rotation;

    public Asteroid(int windowWidth, int windowHeight)
    {
       super(windowWidth, windowHeight);
       rotation = Math.random();
       //setLocation(100,150);
       addVertex(0,-75);
       addVertex(-59,-47);
       addVertex(-73,17);
       addVertex(-33,68);
       addVertex(33,68);
       addVertex(73,17);
       addVertex(59,-47);
       rotate(Math.random() * 180);
       increaseVelocity(1);
       recenter();
    }

    // complete this in version 0.2
    public void updatePosition() {
        rotate(rotation);
        super.updatePosition();
    }
    
}
