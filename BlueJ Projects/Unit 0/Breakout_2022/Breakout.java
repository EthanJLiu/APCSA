import acm.graphics.*;
import acm.program.*;
import acm.util.*;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class Breakout extends GraphicsProgram 
{
    public static final int APPLICATION_WIDTH = 400;
    public static final int APPLICATION_HEIGHT = 600;
    private static final int WIDTH = APPLICATION_WIDTH;
    private static final int HEIGHT = APPLICATION_HEIGHT;
    
    private static final int PADDLE_WIDTH = 60;
    private static final int PADDLE_HEIGHT = 10;
    private static final int PADDLE_Y_OFFSET = 30;
    
    private static final int NBRICKS_PER_ROW = 10;
    private static final int NBRICK_ROWS = 10;
    
    private static final int BRICK_SEP = 4;
    private static final int BRICK_WIDTH = (WIDTH - (NBRICKS_PER_ROW - 1) * BRICK_SEP) / NBRICKS_PER_ROW;
    private static final int BRICK_HEIGHT = 8;
    private static final int BRICK_Y_OFFSET = 70;
    
    private static final int BALL_RADIUS = 10;
    
    private static final int NUM_LIVES = 3;

    /** Global variables declared here.  You should feel free to add others as needed. */
    GRect paddle;
    GOval ball;
    double vx;
    double vy;
    GRect brick;
    GLabel restartButton = null;
    GLabel startButton;
    GLabel youWinLabel;
    GLabel youLoseLabel;
    boolean gameStarted = false;
    boolean clickToContinue = false;
    GLabel continueLabel;
    int numLives;
    int numBricks;

    /** Runs the Breakout program. */
    public void run() {
        setUpGame();
        setStartButton();
        while(true) {
            waitForGameToStart();
            animationLoop();
        }
    }

    public void setUpBricks(){
        numLives = NUM_LIVES;
        numBricks = NBRICKS_PER_ROW*NBRICK_ROWS;
        for(int i = 0; i<NBRICK_ROWS; i++) {
            for(int j = 0; j<NBRICKS_PER_ROW; j++) {
                brick = new GRect(BRICK_SEP/2 + j*(BRICK_WIDTH + BRICK_SEP), BRICK_Y_OFFSET + 2*i*BRICK_HEIGHT, BRICK_WIDTH, BRICK_HEIGHT);
                brick.setFilled(true);
                if(i==0 || i == 1) {
                    brick.setColor(Color.red);
                }else if (i == 2 || i == 3) {
                    brick.setColor(Color.orange);
                }else if (i == 4 || i==5) {
                    brick.setColor(Color.yellow);
                }else if(i==6 || i==7) {
                    brick.setColor(Color.green);
                }else {
                    brick.setColor(Color.cyan);
                }
                add(brick);
            }
        }
    }
    
    public void setUpPaddle() {
        paddle = new GRect(APPLICATION_WIDTH/2-PADDLE_WIDTH/2, APPLICATION_HEIGHT-PADDLE_Y_OFFSET-PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);
        paddle.setFilled(true);
        add(paddle);
    }
    
    public void setUpBall() {
        ball = new GOval(APPLICATION_WIDTH/2 - BALL_RADIUS/2, APPLICATION_HEIGHT/2-BALL_RADIUS, BALL_RADIUS * 2, BALL_RADIUS * 2);
        ball.setFilled(true);
        add(ball);
    }
    
    public void animationLoop() {
        vx = 1 + Math.random()*2;
        vy = 1 + Math.random()*2;
        while(gameStarted) {
            checkForCollision();
            checkEdges();
            pause(5);
            ball.move(vx, vy);
        }
        if(numBricks == 0) {
            winGame();
            setRestartButton();
            }
        if(numLives == 0) {
            loseGame();
            setRestartButton();
        }
    }
    
    public void checkEdges() {
        if(ball.getX() < 0) {
            vx = -vx;
            ball.move(vx,vy);
        }
        if(ball.getX() + 2*BALL_RADIUS > APPLICATION_WIDTH) {
            vx = -vx;
            ball.move(vx,vy);
        }
        if (ball.getY() < 0) {
            vy = -vy;
            ball.move(vx,vy);
        }
        if(ball.getY() > APPLICATION_HEIGHT) {
            numLives--;
            if(numLives>0) { 
                gameStarted = false;
                setContinueLabel();
                remove(ball);
                setUpBall();   
                waitForClicking();
            } else {
                gameStarted = false;
            }
        }
    }
    
    public void checkForCollision() {
        GObject obj = getElementAt(ball.getX(), ball.getY());
        if (obj == null) {
            obj = getElementAt(ball.getX() + 2*BALL_RADIUS, ball.getY());
        }
        if (obj == null){
            obj = getElementAt(ball.getX() , ball.getY()+ 2*BALL_RADIUS);
        }
        if (obj == null) {
            obj = getElementAt(ball.getX() + 2*BALL_RADIUS, ball.getY()+ 2*BALL_RADIUS);
        }
        if (obj == null) {
        
        } else{
            if (obj == paddle){
                vy = -Math.abs(vy);
            }else{
                remove(obj);
                numBricks--;
                vy = -vy;
                if (numBricks == 0) {
                    gameStarted = false;
                }
            }
        }
    }
    
    public void winGame() {
        gameStarted = false;
        remove(ball);
        setUpBall();
        setYouWinLabel();
    }
    
    public void loseGame() {
        gameStarted = false;
        remove(ball);
        setUpBall();
        setYouLoseLabel();
    }
    public void setUpGame() {
        setUpPaddle();        
        setUpBricks();
        setUpBall();
    }
    public void resetGame() {
        removeAll();
        restartButton = null;
        setUpGame();
        numBricks = NBRICKS_PER_ROW*NBRICK_ROWS;
        numLives = NUM_LIVES;
    }
    
    public void setYouWinLabel() {
        youWinLabel = new GLabel("You Win!", 0,0);
        youWinLabel.setFont("Arial-Bold-52");
        youWinLabel.setLocation(WIDTH/2-youWinLabel.getWidth()/2, APPLICATION_HEIGHT/4);
        add(youWinLabel);
    }
    
    public void setYouLoseLabel() {
        youLoseLabel = new GLabel("You Lose.", 0,0);
        youLoseLabel.setFont("Arial-Bold-52");
        youLoseLabel.setLocation(WIDTH/2-youLoseLabel.getWidth()/2, APPLICATION_HEIGHT/4);
        add(youLoseLabel);
    }
    
    public void setRestartButton() {
        restartButton = new GLabel("Restart", 0,0);
        restartButton.setLocation(WIDTH/2-restartButton.getWidth()/2, APPLICATION_HEIGHT*0.75);
        add(restartButton);
    }
    
    public void setStartButton() {
        startButton = new GLabel("Start", 0,0);
        startButton.setLocation(WIDTH/2-startButton.getWidth()/2, APPLICATION_HEIGHT*0.75);
        add(startButton);
    }
    
    public void setContinueLabel() {
        continueLabel = startButton = new GLabel("Click here to continue", 0,0);
        continueLabel.setLocation(WIDTH/2-continueLabel.getWidth()/2, APPLICATION_HEIGHT*0.75);
        add(continueLabel);
    }
    
    public void waitForGameToStart() {
        while(!gameStarted) {
            pause(10);
        }
    }
    
    public void waitForClicking() {
        while(clickToContinue) {
            pause(10);
        }
    }
    
    public void mouseMoved(MouseEvent event) {
        if (paddle != null)
        {
            paddle.setLocation(event.getX()-PADDLE_WIDTH/2, APPLICATION_HEIGHT-PADDLE_Y_OFFSET-PADDLE_HEIGHT);
            if(paddle.getX() < 0) {
                paddle.setLocation(0, APPLICATION_HEIGHT-PADDLE_Y_OFFSET-PADDLE_HEIGHT);
            }
            if(paddle.getX() + PADDLE_WIDTH > APPLICATION_WIDTH) {
                paddle.setLocation(APPLICATION_WIDTH-PADDLE_WIDTH, APPLICATION_HEIGHT-PADDLE_Y_OFFSET-PADDLE_HEIGHT);
            }
        }
    }
    
    public void mouseClicked(MouseEvent event) {
        if(!gameStarted && startButton != null) {
            if(getElementAt(event.getX(), event.getY()) == startButton) {
                remove(startButton);
                gameStarted = true;
                startButton = null;
            }
        } else if(!gameStarted && restartButton != null) {
            if(getElementAt(event.getX(), event.getY()) == restartButton) {
                gameStarted = true;
                removeAll();
                resetGame();
            }
        } else {
            clickToContinue = false;
            remove(continueLabel);
        }
    }
}
