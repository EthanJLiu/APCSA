import acm.graphics.*;
import acm.program.*;
import acm.util.*;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Snake extends GraphicsProgram 
{
    private static final int WINDOW_WIDTH = 600;
    private static final int WINDOW_HEIGHT = 600;
    private static final int SNAKE_LENGTH = 3;
    private static final int SNAKE_SIZE = 20;

    private ArrayList<SnakeChunk> snake = new ArrayList<SnakeChunk>();
    private int lives = 1;
    
    public void init(){
        for (int i=0; i<SNAKE_LENGTH; i++)
        {
            
            SnakeChunk chunk = new SnakeChunk(WINDOW_WIDTH/2-SNAKE_SIZE*i,WINDOW_HEIGHT/2,1,0);
            snake.add(chunk);
            add(chunk.getGChunk());
        }
        addKeyListeners();
    }
    
    public void run()
    {
        while (lives != 0){
            pause(500);
            snake.get(0).move();
            System.out.println(snake.get(0).getXDir());
            System.out.println(snake.get(0).getYDir());
            
            // backwards for loop here
            
            for (int i=1; i < snake.size(); i++){
                 SnakeChunk currentSnake = snake.get(i);
                 SnakeChunk parentSnake = snake.get(i-1);
                
                 currentSnake.move();
                
                if (currentSnake.getIsTurning()){
                     currentSnake.updateDirection(parentSnake.getXDir(), 
                                                  parentSnake.getYDir());
                     currentSnake.changeIsTurning();
                 }
            }
        }
    }
    
    public void keyPressed(KeyEvent e)
    {
        if (e.getKeyCode()==KeyEvent.VK_UP)
        {
            snake.get(0).changeIsTurning();
            snake.get(0).updateDirection(0, -1);
        }
        else if (e.getKeyCode()==KeyEvent.VK_DOWN)
        {
            snake.get(0).changeIsTurning();
            snake.get(0).updateDirection(0, 1);
        }
        else if (e.getKeyCode()==KeyEvent.VK_RIGHT)
        {
            snake.get(0).changeIsTurning();
            snake.get(0).updateDirection(1, 0);
        }
        else if (e.getKeyCode()==KeyEvent.VK_LEFT)
        {
            snake.get(0).changeIsTurning();
            snake.get(0).updateDirection(-1, 0);
        }
        else {
            // do nothing, or maybe we need to add more keys in
        }
    }


}