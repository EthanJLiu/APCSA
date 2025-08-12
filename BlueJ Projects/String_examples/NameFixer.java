
import acm.program.*;

public class NameFixer extends ConsoleProgram
{

    public void run()
    {
        String fullName = readLine("Enter your full name: " );
        int index = fullName.indexOf(" ");
        String first = fullName.substring(0, index);
        String last = fullName.substring(index+1);
        println(last +", " + first );
    }

}
