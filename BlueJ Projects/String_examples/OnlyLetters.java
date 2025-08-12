
import acm.program.*;

public class OnlyLetters extends ConsoleProgram
{
    private static final String alphabet = "abcdefghijklmnopqrstuvwxyz";
    
    public void run()
    {
        String phrase = readLine("Enter a phrase: ");
        println(getOnlyLetters(phrase));
    }
    public String getOnlyLetters(String str) {
        String result = "";
        str = str.toLowerCase();
        for (int i = 0; i<str.length(); i++) {
            String ch = str.substring(i, i+1);
            if(alphabet.indexOf(ch) > -1) {
                result = result + ch;
            }
        }
        return result;
    }
}
