
import acm.program.*;

public class BaseballProgram extends ConsoleProgram
{

    public void run()
    {
        BaseballInning inning;
        inning = new BaseballInning(4);
        inning.getCurrentBatter();
        println("The current batter is " + inning.getCurrentBatter());
        inning.batterBaseHit(2);
        
        println(inning.getBaseRunners());
        println("The current batter is " + inning.getCurrentBatter());

        inning.batterOut();
        
        println(inning.getBaseRunners());
        println("The current batter is " + inning.getCurrentBatter());
        
        inning.batterBaseHit(3);
        
        println("The giants now have " + inning.getRuns() + "runs!");
    }

}
