
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class FlagHW extends GraphicsProgram
{

    public void run()
    {
        Color darkBlue = new Color (4,56,140);
        Color white = new Color(255,255,255);
        Color darkRed = new Color(181, 17, 5);
        
        GRect redBase = new GRect(20, 20, 120, 60);
        redBase.setFilled(true);
        redBase.setColor(darkRed);
            
        GRect verticalBlueLine = new GRect(60, 20, 10, 60);
        verticalBlueLine.setFilled(true);
        verticalBlueLine.setColor(darkBlue);
        
        GRect horizontalBlueLine = new GRect(20, 45, 120,10);
        horizontalBlueLine.setFilled(true);
        horizontalBlueLine.setColor(darkBlue);
            
        GRect horizontalBorder = new GRect(20, 45, 120,10);
        horizontalBorder.setColor(white);
        
        GRect verticalBorder = new GRect(60, 20, 10, 60);
        verticalBorder.setColor(white);
        
        GRect middleSquare = new GRect(60, 45, 10, 10);
        middleSquare.setFilled(true);
        middleSquare.setColor(darkBlue);
        
        add(redBase);
        add(verticalBlueLine);
        add(verticalBorder);
        add(horizontalBlueLine);
        add(horizontalBorder);
        add(middleSquare);
    }

}
