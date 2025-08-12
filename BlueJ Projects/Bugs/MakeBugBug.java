import info.gridworld.actor.*;
import info.gridworld.grid.*;
import info.gridworld.world.*;
import java.awt.Color;

public class MakeBugBug extends Bug
{

    public MakeBugBug()
    {
        super();
    }
    
    @Override
    public void move() {
        int r = (int)(Math.random() * 255);
        int g = (int)(Math.random() * 255);
        int b = (int)(Math.random() * 255);
        Color randColor = new Color(r,g,b);
        Grid<Actor> gr = getGrid();
        if(gr == null)
            return;
        Location loc = getLocation();
        Location next = loc.getAdjacentLocation(getDirection());
        if(gr.isValid(next))
            moveTo(next);
        else
            removeSelfFromGrid();
        Bug bug = new Bug(randColor);
        bug.putSelfInGrid(gr, loc);
    }

}
