
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class Pattern extends GraphicsProgram
{
    private static final double STARTX = 60;
    private static final double STARTY = 40;
    private static final int NUMSTRIPES = 12;
    private static final double WIDTH = 380;
    private static final double STRIPEHEIGHT = 20;

    public void run()
    {
        Color pink = new Color(245, 110, 171);
        Color darkRed = new Color(189, 17, 48);
        
        Color myColor = Color.red;
        for (int i= 0; i<NUMSTRIPES; i++) {
            
            GRect stripe = new GRect(STARTX, STARTY + STRIPEHEIGHT * i, WIDTH, STRIPEHEIGHT);
            stripe.setFilled(true);
            /*if (i%2 == 1) {
                stripe.setColor(pink);
            } else {
                stripe.setColor(darkRed);
            }*/
            
            if(myColor == Color.red) {
                myColor = Color.pink;
            } else {
                myColor = Color.red;
            }
            
            stripe.setColor(myColor);
            add(stripe);
        }
    }

}
