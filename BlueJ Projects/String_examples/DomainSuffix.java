
import acm.program.*;

public class DomainSuffix extends ConsoleProgram
{

    public void run()
    {
        String url = readLine("Enter a URL: ");
        int first = url.indexOf(".");
        String rest = url.substring(first + 1);
        int second = rest.indexOf(".");
        String suffix = rest.substring(second + 1, second + 4);
        println(suffix);
    }

}
