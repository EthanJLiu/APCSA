
import info.gridworld.actor.ActorWorld;
import info.gridworld.grid.Location;
import java.awt.Color;
import info.gridworld.actor.Actor;

public class SharksAndFishMain
{
    public static void main(String[] args)
    {

        ActorWorld world = new ActorWorld();
        
        
        
        world.add(new Location(0, 0), new MaleFish());
        world.add(new Location(0, 1), new MaleFish());
        world.add(new Location(1, 0), new FemaleFish());
        world.add(new Location(1, 1), new FemaleFish()); 
        world.add(new Location(2, 2), new MaleFish());
        world.add(new Location(2, 0), new MaleFish());
        world.add(new Location(2, 1), new FemaleFish());
        world.add(new Location(0,2), new FemaleFish()); 
        world.add(new Location(1, 2), new FemaleFish());
        
        
        world.add(new Location(9,9), new Shark());
        world.add(new Location(8,9), new Shark());
        world.add(new Location(9,8), new Shark());
        world.add(new Location(8,8), new Shark());
        world.add(new Location(7,7), new Shark());
        world.add(new Location(7,8), new Shark());
        world.add(new Location(7,9), new Shark());
        world.add(new Location(8,7), new Shark());
        world.add(new Location(9,7), new Shark());
        
        
        
        
        world.show();
    }
}