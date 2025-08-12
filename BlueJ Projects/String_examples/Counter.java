
import acm.program.*;

public class Counter extends ConsoleProgram
{

    public void run()
    {
        String str = readLine("Enter some text: ");
        String letter = readLine("What letter do you want to search for? ");
        int num = countLetters(str, letter);
        println("There are " + num + " " + letter + "'s in " + str + ".");        
    }

    public int countLetters(String str, String letter) {
        int result = 0;
        while(str.indexOf(letter) > -1) {
            int index = str.indexOf(letter);
            str = str.substring(index + 1);
            result++;
        }
        return result;
    }
}
