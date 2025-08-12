import java.awt.Color;
import java.util.ArrayList;
import info.gridworld.actor.Actor;
import info.gridworld.grid.*;

public class FemaleFish extends Fish
{
    // constants
    private final static int GESTATIONPERIOD = 4;
    
    // private instance variables
    private int turnsPregnant;
    
    public FemaleFish()
    {
        super();  // needed to call Fish constructor, which initializes age
        setColor(Color.PINK);
        turnsPregnant = 0;
    }
    
    // finish this up
    @Override 
    public void processActors(ArrayList<Actor> actors) {
        
        for(Actor a : actors) {
            if(a instanceof MaleFish && getAge()>=BREEDAGE) {
                turnsPregnant = 1;
                setColor(Color.RED);
            }
        }
    }
    
    @Override
    public void act() {
        if(getGrid() == null)
            return;
            
        
        if(turnsPregnant>0)
            turnsPregnant += 1;
        if(turnsPregnant >= GESTATIONPERIOD)   
            giveBirth();
        super.act();
    }
    
    public void giveBirth() {
        Location loc = getLocation();
        Grid<Actor> gr = getGrid();
        ArrayList<Location> emptySpots = gr.getEmptyAdjacentLocations(loc);
        ArrayList<Location> validEmptySpots = new ArrayList<Location>();
        
        for(Location l : emptySpots){
            if(gr.isValid(loc))
                validEmptySpots.add(l);
        }
        if(validEmptySpots.size() > 0) {
            int index = (int)(Math.random() * validEmptySpots.size());
            Location birthSpot = validEmptySpots.get(index);
            
            Fish babyFish;
            if(Math.random() < 0.5) 
                babyFish = new MaleFish();
            else
                babyFish = new FemaleFish();
            
            babyFish.putSelfInGrid(gr, birthSpot);
        }
    }
}
