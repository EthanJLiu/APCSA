import java.awt.*;
import java.util.*;
import acm.program.*;

public class ParticlesProgram extends Program
{
    //add constants for particle types here
    public static final int EMPTY = 0;
    public static final int METAL = 1;
    public static final int SAND = 2;
    public static final int WATER = 3;
    public static final int ICE = 4;
    public static final int RUBBER = 5;
    public static final int HELIUM = 6;

    public static final int BALLOON = 1000;
    public static final int BALLOONMINION = 1001;
    public static final int POPPEDBALLOON = 1002;

    //do not add any more private instance variables
    private Particle[][] grid;
    private ParticlesDisplay display;

    public void init()
    {
        initVariables(120, 80);
    }    

    public void initVariables(int numRows, int numCols)
    {
        String[] names;
        names = new String[7];
        names[EMPTY] = "Empty";
        names[METAL] = "Metal";
        names[SAND] = "Sand";   
        names[WATER] = "Water";
        names[ICE] = "Ice";
        names[RUBBER] = "Rubber";
        names[HELIUM] = "Helium";

        display = new ParticlesDisplay("Particles Game", 
            numRows, numCols, names);
        // initialize the grid here (task 0.1)
        grid = new Particle[numRows][numCols];
        for(int r = 0; r< numRows; r++) {
            for(int c = 0; c<numCols; c++) {
                grid[r][c] = new Empty();
            }
        }
    }

    //called when the user clicks on a location using the given particleType
    private void locationClicked(int row, int col, int particleType)
    {
        // finish this cascading if (task 0.2)
        if (particleType == EMPTY)
            grid[row][col] = new Empty();
        else if (particleType == METAL)
            grid[row][col] = new Metal(); 
        else if (particleType == SAND)
            grid[row][col] = new Sand(); 
        else if (particleType == WATER)
            grid[row][col] = new Water(); 
        else if (particleType == ICE)
            grid[row][col] = new Ice();
        else if(particleType == RUBBER)
            grid[row][col] = new Rubber();
        else if(particleType == HELIUM) 
            grid[row][col] = new Helium();
    }

    //called repeatedly.
    //causes one random particle to maybe do something.
    public void step()
    {
        int row = (int)(Math.random() * grid.length);
        int col = (int)(Math.random() * grid[0].length);
        Particle particle = grid[row][col];

        if(particle.getType() == EMPTY || particle.getType() == METAL)
            return;
        else if (particle.getType() == SAND) 
            tryToMoveDown(row,col, true);
        else if (particle.getType() == WATER)
            waterBehavior(row, col);
        else if(particle.getType() == ICE) 
            meltIce(row,col, particle);
        else if(particle.getType() == HELIUM){
            if(Math.random() < 0.1)
                heliumBehavior(row, col);
        }
        else if (particle.getType() == BALLOON) {
            balloonBehavior(row,col);
        }
        else if(particle.getType() == POPPEDBALLOON) {
            if(Math.random() < 0.01)
                poppedBalloonBehavior(row,col);

        }

    }

    public void heliumBehavior(int row, int col) {
        int direction = (int)(Math.random() *3);
        if(direction == 0)
            tryToMoveUp(row,col, true);
        else if (direction == 1)
            tryToMoveLeft(row,col);
        else
            tryToMoveRight(row,col);
        if(checkForCollisions(row, col, RUBBER)){
            turnRubberToBalloon(row, col);
        }

    }

    public void poppedBalloonBehavior(int row, int col) {

        if(checkForCollisions(row, col, WATER) && !checkForCollisions(row,col, EMPTY)) {
            tryToMoveUp(row,col, true);
        } else if(checkForCollisions(row, col, WATER) && checkForCollisions(row,col, EMPTY)) {

        } else if(row != grid.length-1) {
            int direction = (int)(Math.random() *3);
            if(direction ==0)
                tryToMoveDown(row,col, false);
            else if (direction == 1)
                tryToMoveLeft(row,col);
            else
                tryToMoveRight(row,col);
        }

    }

    public void balloonBehavior(int row, int col) {
        Balloon b = (Balloon)(grid[row][col]);
        b.addHelium(checkForCollisions(row+3, col, HELIUM));
        inflateBalloon(row, col, b.getBalloonSize());
        if(Math.random() < 0.01){
            moveBalloonMinionsUp(row,col, b.getBalloonSize());
        }
    }

    public void moveBalloonMinionsUp(int row, int col, int balloonSize) {
        boolean levelOneCanMoveUp = row > 1 && grid[row-2][col-1].getType() != METAL 
            && grid[row-2][col].getType() != METAL 
            && grid[row-2][col+1].getType() != METAL;

        boolean levelTwoCanMoveUp = row > 2 && grid[row-3][col-2].getType() != METAL
            && grid[row-3][col-1].getType() != METAL
            && grid[row-3][col].getType() != METAL
            && grid[row-3][col+1].getType() != METAL
            && grid[row-3][col+2].getType() != METAL;

        boolean levelThreeCanMoveUp = row > 3 && grid[row-4][col-3].getType() != METAL
            && grid[row-4][col-2].getType() != METAL
            && grid[row-4][col -1].getType() != METAL
            && grid[row-4][col].getType() != METAL
            && grid[row-4][col+1].getType() != METAL
            && grid[row-4][col+2].getType() != METAL
            && grid[row-4][col+3].getType() != METAL;

        if (levelOneCanMoveUp && balloonSize == 1){
            grid[row-1][col] = grid[row][col];
            grid[row][col] = new BalloonMinion();
            for (int c=-1; c<=1; c++){
                grid[row-2][col+c] = new BalloonMinion();
                grid[row+1][col+c] = new Empty();
            }
        } else if (levelTwoCanMoveUp && balloonSize == 2) {
            grid[row-1][col] = grid[row][col];
            grid[row][col] = new BalloonMinion();
            for (int c=-2; c<=2; c++){
                grid[row-3][col+c] = new BalloonMinion();
                grid[row+2][col+c] = new Empty();
            }
        } else if(levelThreeCanMoveUp && balloonSize == 3) {
            grid[row-1][col] = grid[row][col];
            grid[row][col] = new BalloonMinion();
            for (int c=-3; c<=3; c++){
                grid[row-4][col+c] = new BalloonMinion();
                grid[row+3][col+c] = new Empty();
            }
        } else {
            pop(row, col, balloonSize);
        }
    }

    public void inflateBalloon(int row, int col, int balloonSize) {
        if(balloonSize == 1) {
            for(int r = 0; r< 3; r++) {
                for(int c = 0; c< 3; c++) {
                    if(grid[row-1+r][col-1+c].getType() != BALLOON)
                        grid[row-1+r][col-1+c]= new BalloonMinion();
                }
            }
        } else if(balloonSize == 2) {
            for(int r = 0; r< 5; r++) {
                for(int c = 0; c< 5; c++) {
                    if(grid[row-2+r][col-2+c].getType() != BALLOON)
                        grid[row-2+r][col-2+c]= new BalloonMinion();
                }
            }
        } else if(balloonSize == 3) {
            for(int r = 0; r< 7; r++) {
                for(int c = 0; c< 7; c++) {
                    if(grid[row-3+r][col-3+c].getType() != BALLOON)
                        grid[row-3+r][col-3+c]= new BalloonMinion();
                }
            }
        } else {
            pop(row, col, balloonSize);
        }
    }

    public void pop(int row, int col, int balloonSize) {
        for(int r =0; r<7; r++) {
            for(int c = 0; c<7; c++) {
                if(grid[row-balloonSize+r][col-balloonSize+c].getType() == BALLOONMINION ||grid[row-balloonSize+r][col-balloonSize+c].getType() == BALLOON) {
                    grid[r+row-balloonSize][c+col-balloonSize] = new Empty();
                }
            }
        }
        for(int i =0; i<3; i++) {
            int randCol = (int)(Math.random() * 7);
            int randRow = (int)(Math.random() * 7);
            grid[row-balloonSize + randRow][col-balloonSize + randCol ] = new PoppedBalloon();
        }
    }

    public void turnRubberToBalloon(int row, int col) {
        if(grid[row-1][col].getType()== RUBBER){ 
            grid[row-1][col] = new Balloon();
            grid[row][col] = new Empty();
        }else if (grid[row-1][col+1].getType()== RUBBER){
            grid[row-1][col+1] = new Balloon();
            grid[row][col] = new Empty();
        }else if(grid[row][col+1].getType()== RUBBER){
            grid[row][col+1] = new Balloon();
            grid[row][col] = new Empty();
        }else if(grid[row+1][col+1].getType()== RUBBER){
            grid[row+1][col+1] = new Balloon();
            grid[row][col] = new Empty();
        }else if(grid[row+1][col].getType()== RUBBER){
            grid[row+1][col] = new Balloon();
            grid[row][col] = new Empty();
        }else if(grid[row+1][col-1].getType()== RUBBER){
            grid[row+1][col-1] = new Balloon();
            grid[row][col] = new Empty();
        }else if(grid[row][col-1].getType()== RUBBER){
            grid[row][col-1] = new Balloon();
            grid[row][col] = new Empty();
        }else{ 
            grid[row-1][col-1] = new Balloon();
            grid[row][col] = new Empty();
        }
    }

    public Particle rubberNearHelium(int row, int col) {
        if(grid[row-1][col].getType()== RUBBER) //North
            return grid[row-1][col];
        else if (grid[row-1][col+1].getType()== RUBBER)//
            return grid[row-1][col+1];
        else if(grid[row][col+1].getType()== RUBBER)
            return grid[row][col+1];
        else if(grid[row+1][col+1].getType()== RUBBER)
            return grid[row+1][col+1];
        else if(grid[row+1][col].getType()== RUBBER)
            return grid[row+1][col];
        else if(grid[row+1][col-1].getType()== RUBBER)
            return grid[row+1][col-1];
        else if(grid[row][col-1].getType()== RUBBER)
            return grid[row][col-1];
        else 
            return grid[row-1][col-1];
    }

    public boolean checkForCollisions(int row, int col, int particle) {
        return(row > 0 && row<grid.length-1 && col > 0 && col<grid[0].length-1 && 
            (grid[row-1][col].getType()== particle || //North
                grid[row-1][col+1].getType()== particle || //Northeast
                grid[row][col+1].getType()== particle || //East
                grid[row+1][col+1].getType()== particle || //Southeast
                grid[row+1][col].getType()== particle || //South
                grid[row+1][col-1].getType()== particle || //Southwest
                grid[row][col-1].getType()== particle || //West
                grid[row-1][col-1].getType()== particle)); //Northwest
    }

    public void meltIce(int row, int col, Particle particle) {
        //typecasting particle into an ice particle
        Ice ice = (Ice)(particle);
        ice.increment();
        if(ice.hasMelted())
            grid[row][col] = new Water();
    }

    public void waterBehavior(int row, int col) {
        int direction = (int)(Math.random() *3);
        if(direction ==0)
            tryToMoveDown(row,col, false);
        else if (direction == 1)
            tryToMoveLeft(row,col);
        else
            tryToMoveRight(row,col);
    }

    public void tryToMoveUp(int row, int col, boolean canFloatThroughWater) {
        if(row != 0 && (grid[row-1][col].getType() == EMPTY || grid[row-1][col].getType() == HELIUM ||
            canFloatThroughWater && grid[row-1][col].getType() == WATER)){                
            Particle save = grid[row][col];    
            grid[row][col] = grid[row-1][col];
            grid[row-1][col] = save;
        }
    }

    public void tryToMoveDown(int row, int col, boolean canFallThroughWater) {
        if(row != grid.length-1 && (grid[row+1][col].getType() == EMPTY || 
            canFallThroughWater && grid[row+1][col].getType() == WATER)){
            Particle save = grid[row][col];
            grid[row][col] = grid[row+1][col];
            grid[row+1][col] = save;
        }
    }

    public void tryToMoveLeft(int row, int col) {
        if(col != 0 && grid[row][col-1].getType() == EMPTY){
            Particle save = grid[row][col];
            grid[row][col] = grid[row][col-1];
            grid[row][col-1] = save;
        }
    }

    public void tryToMoveRight(int row, int col) {
        if(col != grid[0].length-1 && grid[row][col+1].getType() == EMPTY){
            Particle save = grid[row][col];
            grid[row][col] = grid[row][col+1];
            grid[row][col+1] = save;
        }
    }

    //copies each element of grid into the display (don't modify this)
    public void updateDisplay()
    {
        for (int r=0; r<grid.length; r++)
            for (int c=0; c<grid[0].length; c++)
                display.setColor(r, c, grid[r][c].getColor());
    }

    // repeatedly calls step and updates the display
    // (don't modify this)
    public void run()
    {
        while (true)
        {
            for (int i = 0; i < display.getSpeed(); i++)
                step();
            updateDisplay();
            display.repaint();
            display.pause(1);  //wait for redrawing and for mouse
            int[] mouseLoc = display.getMouseLocation();
            if (mouseLoc != null)  //test if mouse clicked
                locationClicked(mouseLoc[0], mouseLoc[1], display.getTool());
        }
    }
}
