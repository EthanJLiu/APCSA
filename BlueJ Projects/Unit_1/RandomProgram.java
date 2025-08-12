import acm.program.*;

public class RandomProgram extends ConsoleProgram
{

    public void run()
    {
        while(true) {
            println((int)(Math.random() * 10) + 1);
            pause(50);
        }
    }

}
