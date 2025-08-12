
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class BouncingBamdad extends GraphicsProgram
{
    
    GImage natasha;
    double vx;
    double vy;
    public void setUp() {
        vx = 1.0;
        vy = 1.0;
        
        natasha = new GImage("natasha.jpg", 100, 100);
        natasha.scale(1);
        add(natasha);
        
        
    }
    
    public void animationLoop() {
        while (1<2) {
            pause(1);
            natasha.move(vx,vy);
            if (natasha.getX() > getWidth() - natasha.getWidth())  {
                vx = vx * -1;
            }
            if(natasha.getY() > getHeight()-natasha.getHeight()) {
                vy = vy * -1;
            }
            if (natasha.getX() < 0)  {
                vx = vx * -1;
            }
            if(natasha.getY() < 0) {
                vy = vy * -1;
            }
        }
    }
    
    public void run()
    {
        setUp();
        animationLoop();
    }

}
