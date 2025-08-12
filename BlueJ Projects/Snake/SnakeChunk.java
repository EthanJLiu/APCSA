import acm.graphics.*;
import acm.program.*;
import acm.util.*;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;


public class SnakeChunk
{
    private static final int SNAKE_SIZE = 20;
    
    private int x;
    private int y;
    private int xDir; // +1 if we're moving to the right, -1 if left
    private int yDir; // +1 if we're moving to down, -1 if up
    private GRect gChunk;
    private boolean isTurning = false;

    public SnakeChunk(int xPos, int yPos, int xDirection, int yDirection)
    {
        x = xPos;
        y = yPos;
        xDir = xDirection;
        yDir = yDirection;
        gChunk = new GRect(x, y, SNAKE_SIZE, SNAKE_SIZE);
        gChunk.setColor(Color.red);
        gChunk.setFilled(true);
    }
    
    public void move(){
        x = x + xDir * SNAKE_SIZE;
        y = y + yDir * SNAKE_SIZE;
        
        gChunk.setX(x);
        gChunk.setY(y);
    }
    
    public void updateDirection(int newXDir, int newYDir)
    {
        xDir = newXDir;
        yDir = newYDir;
    }
    
    public int getXDir(){
        return xDir;
    }
    
    public int getYDir(){
        return yDir;
    }
    
    public int getX(){
        return x;
    }
    
    public int getY(){
        return y;
    }
    
    public GRect getGChunk(){
        return gChunk;
    }
    
    public boolean getIsTurning(){
        return isTurning;
    }
    
    public void changeIsTurning(){
        isTurning = !isTurning;
    }

}