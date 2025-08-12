
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class YanaRandomProgram extends GraphicsProgram
{

    public void run()
    {
        GOval balloon = new GOval(getWidth()/2 - 50, getHeight()/2 - 60, 100, 120);
        balloon.setFilled(true);
        balloon.setColor(Color.green);
        add(balloon);

        GLabel balloonLabel = new GLabel("Girl or Boy?",0,0);
        balloonLabel.setFont("Times-Bold");
        balloonLabel.setLocation(getWidth()/2 - (balloonLabel.getWidth()/2), getHeight()/2);
        add(balloonLabel);

        GLabel revealLabel = new GLabel("Click to Reveal", 0, 0);
        revealLabel.setFont("Times-Bold");
        revealLabel.setLocation(getWidth()/2 - (revealLabel.getWidth()/2), getHeight()/2 + 100);
        add(revealLabel);
        waitForClick();
        remove(balloon);
        remove(revealLabel);
        remove(balloonLabel);
        
        if (Math.random() <0.5)
        {
            explode("GIRL", Color.pink);
        } else {
            explode("BOY", Color.blue);
        }
    }
    
    public void explode(String gender, Color genderColor ) {
        int colorExplosion = (int)(Math.random() * 501) + 100;
        for (int i=0; i<colorExplosion; i++)
        {
            double diam = Math.random() * 100 + 25;
            double x = Math.random() * (getWidth() - diam);
            double y = Math.random() * (getHeight() - diam);
            GOval circle = new GOval(x, y, diam, diam);
            circle.setFilled(true);
            Color myColor;
            int alpha = (int)(Math.random() * 256);
            if(gender.equals("GIRL")) {
                int red = (int)(Math.random() * 240);
                myColor = new Color(red, 0, 100, alpha);
            } else {
                int blue = (int)(Math.random() * 210);
                myColor = new Color(0, 10, blue, alpha);
            }
            circle.setColor(myColor);
            add(circle);
            pause(10);
            GLabel label = new GLabel(gender + "!!!!", 0, 0);
            label.setFont("Times-Bold-100");
            label.setColor(genderColor);
            label.setLocation(getWidth()/2 - (label.getWidth()/2), getHeight()/2 + 100);
            add(label);
        }
    }
}