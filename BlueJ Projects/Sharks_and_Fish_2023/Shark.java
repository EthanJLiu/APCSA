
import info.gridworld.actor.Critter;
import java.util.ArrayList;
import info.gridworld.actor.Actor;
import java.awt.Color;
import info.gridworld.grid.*;

public class Shark extends Critter
{
    // constants
    private static final int MUSTEAT = 8;

    // private instance variables
    private int turnsSinceEaten;
    
    public Shark()
    {
        super();
        setColor(Color.black);
        turnsSinceEaten = 0;
    }
    
    // finish this up
    @Override
    public ArrayList<Location> getMoveLocations() {
        ArrayList<Location> result = new ArrayList<Location>();
        Grid<Actor> gr = getGrid();
        Location current = getLocation();
        int dir = getDirection();
        
        Location frontLeft = current.getAdjacentLocation(dir + Location.HALF_LEFT);
        if(gr.isValid(frontLeft) && gr.get(frontLeft) == null) {
            result.add(frontLeft);
        }
        
        Location frontRight = current.getAdjacentLocation(dir + Location.HALF_RIGHT);
        if(gr.isValid(frontRight) && gr.get(frontRight) == null) {
            result.add(frontRight);
        }
        Location front = current.getAdjacentLocation(dir);
        if(gr.isValid(front) && gr.get(front) == null) {
            result.add(front);
        }
        
        return result;
    }
    
    @Override 
    public void makeMove(Location loc) {
        Location current = getLocation();
        int dir = current.getDirectionToward(loc);
        setDirection(dir);
        if(current.equals(loc)) {
            int currentDir = getDirection();
            if(Math.random() < 0.5) {
                setDirection(currentDir + Location.HALF_RIGHT);
            } else {
                setDirection(currentDir + Location.HALF_LEFT);
            }
        }
        
        super.makeMove(loc);
        
    }
    
    @Override
    public void processActors(ArrayList<Actor> actors) {
        if(actors.size() > 0) {
            int index = (int)(Math.random() * actors.size());
            Actor a = actors.get(index);
            if(a instanceof Fish) {
                a.removeSelfFromGrid();
                turnsSinceEaten = 0;
            }
        }
          
    }
    
    @Override
    public void act() {
        super.act();
        turnsSinceEaten++;
        if(turnsSinceEaten > MUSTEAT) {
            removeSelfFromGrid();
        }
    }
    
    
    
    
}
