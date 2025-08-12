
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;
import java.util.Random;

public class EventDrivenHW extends GraphicsProgram
{
    private static final double WINDOW_WIDTH = 754; 
    private static final double WINDOW_HEIGHT = 492;
    private static final int BOX_SIZE = 100;
    private static final int BUTTON_SIZE = 30;
    
    GRect changeColorButton;
    GRect box;
    Random randomRGB = new Random();
    int r; 
    int g; 
    int b; 
    Color randomColor;
    public void run()
    {
        setBox();
        setChangeColorButton();
    }
    
    public void setBox() {
        box = new GRect(WINDOW_WIDTH/2 - BOX_SIZE/2, WINDOW_HEIGHT/3 - BOX_SIZE/2, BOX_SIZE, BOX_SIZE);
        box.setFilled(true);
        box.setColor(Color.black);
        add(box);
    }
    
    public void setChangeColorButton() {
        changeColorButton = new GRect(WINDOW_WIDTH/2 - BUTTON_SIZE/2, WINDOW_HEIGHT*0.75 - BUTTON_SIZE, BUTTON_SIZE, BUTTON_SIZE);
        changeColorButton.setFilled(true);
        add(changeColorButton);
        GLabel changeColorButtonLabel = new GLabel ("Press to make the square change colors", WINDOW_WIDTH/2 - BUTTON_SIZE*3.5, WINDOW_HEIGHT*0.75 + BUTTON_SIZE);
        add(changeColorButtonLabel);
    }
    
    public void changeBoxColor() {
        r = randomRGB.nextInt(255);
        g = randomRGB.nextInt(255);
        b = randomRGB.nextInt(255);
        randomColor = new Color(r,g,b);
        box.setColor(randomColor);
    }
    public void mouseClicked(MouseEvent event) {
        if(getElementAt(event.getX(), event.getY()) == changeColorButton) {
            changeBoxColor();
        } 
    }
    
}
