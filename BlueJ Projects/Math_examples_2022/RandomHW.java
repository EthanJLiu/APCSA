package Math_examples_2022;


import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class RandomHW extends GraphicsProgram
{
    private int BOX_SIZE = 60;
    GRect square;
    int r;
    int g;
    int b;
    double xPos;
    double yPos;
    Color randColor;
    public void run()
    {
        createBox();
        editBox();
    }
    public void createBox() {
        square = new GRect(0, 0, BOX_SIZE,BOX_SIZE);
        square.setFilled(true);
        add(square);
    }
    public void editBox() {
        r = (int)(Math.random() * 256);
        g = (int)(Math.random() * 256);
        b = (int)(Math.random() * 256);
        xPos = Math.random() * (getWidth()-BOX_SIZE);
        yPos = Math.random() * (getHeight()-BOX_SIZE);
        randColor = new Color(r,g,b);
        square.setColor(randColor);
        square.setLocation(xPos, yPos);
    }
    public void mouseClicked(MouseEvent event) {
        if(getElementAt(event.getX(), event.getY()) == square) {
            editBox();
        }
    }
}
