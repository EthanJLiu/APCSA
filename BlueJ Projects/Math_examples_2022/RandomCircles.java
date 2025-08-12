package Math_examples_2022;


import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class RandomCircles extends GraphicsProgram
{

    public void run()
    {
       int howMany = (int)(Math.random() * 401) + 100;
       for (int i = 0; i<howMany; i++) {
           double diam = Math.random() * 151 + 50;
           
           double x = Math.random()*(getWidth() - diam);
           double y = Math.random()*(getHeight() - diam);
           
           int r = (int)(Math.random() * 256);
           int g = (int)(Math.random() * 256);
           int b = (int)(Math.random() * 256);
           int alpha = (int)(Math.random() * 256);
           Color myColor = new Color(r,g,b, alpha);
           GOval circle = new GOval(x, y, diam, diam);
           circle.setFilled(true);
           
           circle.setColor(myColor);
           add(circle);
           pause (50);
       }
    }


}
