
import info.gridworld.actor.*;
import info.gridworld.grid.*;
import info.gridworld.world.*;

public class BugWorld
{
    public static void main(String[] args)
    {
        ActorWorld world = new ActorWorld();
        //world.add(new BoxBug(10));
        //world.add(new Rock());
        //world.add(new SHPBug());
        //world.add(new LeftBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        world.add(new MakeBugBug());
        
        world.show();
        
    }
}
