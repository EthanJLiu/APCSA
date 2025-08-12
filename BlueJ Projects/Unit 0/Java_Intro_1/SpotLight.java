
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class SpotLight extends GraphicsProgram
{
    private static final double LIGHT_RADIUS = 100;
    GOval light; 
    public void run()
    {
        
        light = new GOval(0,0,LIGHT_RADIUS*2,LIGHT_RADIUS*2);
        light.setFilled(true);
        light.setColor(Color.yellow);
        add(light);
    }
    
    public void mouseMoved(MouseEvent event) {
        light.setLocation(event.getX()-LIGHT_RADIUS,event.getY()-LIGHT_RADIUS);
    }
}
