
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;
import java.util.*;
import java.applet.AudioClip;
import acm.util.MediaTools;

public class AsteroidsGame extends GraphicsProgram
{
    // uncomment out the line below in version 0.4.1
    private final int MAX_BULLETS = 5;
    
    private ArrayList<Asteroid> asteroids;

    private boolean playing;

    private GLabel notificationLabel, scoreLabel;

    // uncomment out the line below in version 0.4.1
    private Ship ship;

    // uncomment out the line below in version 0.5.2
    // (and don't forget to write bullets = new ArrayList<Bullet>() in the initializeVariables method!)
    private ArrayList<Bullet> bullets; 

    private int level;
    private int numLivesRemaining;
    private int score;
    private AudioClip thrustClip, fireClip, bigBangClip, mediumBangClip, smallBangClip;

    public void initializeVariables()
    {
        thrustClip = MediaTools.loadAudioClip("thrust.wav");   
        fireClip = MediaTools.loadAudioClip("fire.wav");   
        bigBangClip = MediaTools.loadAudioClip("bangLarge.wav");   
        mediumBangClip = MediaTools.loadAudioClip("bangMedium.wav");   
        smallBangClip = MediaTools.loadAudioClip("bangSmall.wav");   

        level = 0;
        numLivesRemaining = 3;
        score = 0;

        notificationLabel = new GLabel("(up) = thrust, (left) = rotate left, (right) = rotate right, (space) = fire. Click mouse to continue");
        notificationLabel.setColor(Color.WHITE);
        notificationLabel.setFont("Courier-Plain-12");
        notificationLabel.setLocation((getWidth()-notificationLabel.getWidth())/2, getHeight()/2-40);
        add(notificationLabel);

        scoreLabel = new GLabel("Score:"+score);
        scoreLabel.setColor(Color.WHITE);
        scoreLabel.setFont("Courier-Plain-10");
        scoreLabel.setLocation(16, 16);
        add(scoreLabel);

        asteroids = new ArrayList<Asteroid>();
        makeShip();
        makeAsteroids();

        bullets = new ArrayList<Bullet>();
    }
    public void makeShip() {
        ship = new Ship(getWidth(), getHeight());
        ship.setLocation(getWidth()/2,getHeight()/2);
        add(ship);
    }
    
    public void resetAfterLoss() {
        level = 0;
        numLivesRemaining = 3;
        score = 0;
        scoreLabel.setText("Score: " + score);
        for(int i = 0; i<asteroids.size(); i++) {
            remove(asteroids.get(i));
            asteroids.remove(i);
            i--;
        }
        makeAsteroids();
    }

    private void makeAsteroids()
    {
        for(int i = 0; i < level + 3; i++) {
            Asteroid a = new Asteroid(getWidth(), getHeight());

            a.setLocation(Math.random()*getWidth(), Math.random()*getHeight());
            while(Math.abs(a.getX() - ship.getX()) < 100 && (Math.abs(a.getY() - ship.getY())) < 100){
                a.setLocation(Math.random()*getWidth(), Math.random()*getHeight());

            }
            asteroids.add(a);
        }
        for(Asteroid a : asteroids) {
            add(a);
        }

    }
    public void run()
    {
        // code for version 0.1.1 goes here
        initializeVariables();
        setBackground(Color.BLACK);

        while(true) {
            for(Asteroid a : asteroids) {
                a.updatePosition();
                pause(3);
            }

            for(int i =0; i<bullets.size(); i++) {
                if(bullets.get(i).stillMoving()){
                    bullets.get(i).updatePosition();
                } else {
                    remove(bullets.get(i));
                    bullets.remove(i);
                    i--;
                }
            }
            if(playing) {
                ship.updatePosition();

                for(int i = 0; i<bullets.size(); i++) {
                    Asteroid a = checkForCollisions(bullets.get(i));
                    if(a != null) {
                        shotAsteroid(a);
                        remove(bullets.get(i));
                        bullets.remove(bullets.get(i));
                    }
                }

                if(asteroids.size() ==0) {
                    level++;
                    makeAsteroids();
                }
                shipCollided();
            }
        }
    }

    public void keyPressed(KeyEvent e) {
        if(playing) {
            if(e.getKeyCode() == KeyEvent.VK_RIGHT) 
                ship.rotate(15);
            if(e.getKeyCode() == KeyEvent.VK_LEFT) 
                ship.rotate(-15);
            if(e.getKeyCode() == KeyEvent.VK_UP){
                ship.increaseVelocity(0.3);
                thrustClip.play();
            }
            if(e.getKeyCode() == KeyEvent.VK_SPACE) {
                if(bullets.size()<=MAX_BULLETS) {
                    Bullet b = ship.makeBullet(getWidth(), getHeight());
                    bullets.add(b);
                    add(b);
                    fireClip.play();
                }
                
            }
        }

    }

    // uncomment out the line below in version 0.6

    private Asteroid checkForCollisions(GVectorPolygon obj)
    {
        for (Asteroid a:asteroids)
            if (a.getBounds().intersects(obj.getBounds()))
            {
                return a;
            }
        return null;       
    }

    public void shipCollided(){
        if(checkForCollisions(ship) != null) {
            playing = false;
            remove(ship);
            makeShip();
            numLivesRemaining--;
            if(numLivesRemaining <= 0)
                resetAfterLoss();
            
        }

    }

    public void shotAsteroid(Asteroid a) {
        if(!(a instanceof MediumAsteroid) && !(a instanceof SmallAsteroid)) {
            splitIntoMedAsteroids(a);
            score++;
            scoreLabel.setText("Score: " + score);
        }
        if(a instanceof MediumAsteroid) {
            splitIntoSmallAsteroids(a);
            score+=2;
            scoreLabel.setText("Score: " + score);
        }
        if(a instanceof SmallAsteroid) {
            score +=3;
            scoreLabel.setText("Score: " + score);
            smallBangClip.play();
        }
        remove(a);
        asteroids.remove(a);

    }
    public void splitIntoMedAsteroids(Asteroid a) {
        int newAngle = (int) (Math.random() * 360);
        for(int i = 0; i<3; i++) {
            Asteroid medAsteroid = new MediumAsteroid(getWidth(), getHeight());
            asteroids.add(medAsteroid);
            medAsteroid.setLocation(a.getX(), a.getY());
            add(medAsteroid);
            medAsteroid.rotate(newAngle + 120*i);
            medAsteroid.increaseVelocity(1.5);
        }
        bigBangClip.play();
    }
    
    public void splitIntoSmallAsteroids(Asteroid a) {
        int newAngle = (int) (Math.random() * 360);
        for(int i = 0; i<3; i++) {
            Asteroid smallAsteroid = new SmallAsteroid(getWidth(), getHeight());
            asteroids.add(smallAsteroid);
            smallAsteroid.setLocation(a.getX(), a.getY());
            add(smallAsteroid);
            smallAsteroid.rotate(newAngle + 120*i);
            smallAsteroid.increaseVelocity(2);
        }
        mediumBangClip.play();
    }
    public void mouseClicked(MouseEvent evnt) {
        playing = true;
    }
}
