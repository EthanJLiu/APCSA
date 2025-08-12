
import acm.program.*;

public class Geekafier extends ConsoleProgram
{

    public void run()
    {
        String input = readLine("Enter a name or phrase: ");
        String geekyString = geekify(input);
        println ("Your result is: " + geekyString);
    }
    
    public String geekify(String str) {
        String result  = replace(str, "a", "@");
        result = replace(result, "e","3");
        result = replace(result, "o","0");
        result = replace(result, "s","$");
        return result;
    }
    
    public String replace(String str, String letter, String symbol) {
        while(str.indexOf(letter)>-1) {
            int index = str.indexOf(letter);
            str = str.substring(0,index) + symbol + str.substring(index+1);
        }
        return str;
    }
}
