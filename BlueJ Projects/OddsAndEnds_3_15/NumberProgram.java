
import acm.program.*;

public class NumberProgram extends ConsoleProgram
{

    public void run()
    {
        int num = Integer.MAX_VALUE - 10;
        for(int i=0; i<20; i++) {
            println (num);
            num++;
        }
        
    }

}
