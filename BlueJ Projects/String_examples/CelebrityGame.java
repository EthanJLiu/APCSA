
import acm.program.*;

public class CelebrityGame extends ConsoleProgram
{

    public void run()
    {
        String celebrityName = readLine("Enter the name of a celebrity: ");
        for(int i =0; i <1000; i++) {
            println("");
        }
        println(giveHint(celebrityName));
        String guess = readLine("Enter your guess: ");
        if(guess.equals(celebrityName)) {
            println("Correct!");
        } else {
            println("Incorrect, the right answer is " + celebrityName + ".");
        }
    }
    public String giveHint(String str) {
        String firstName = str.substring(0, str.indexOf(" "));
        String lastName = str.substring(str.indexOf(" ") + 1, str.length());
        if(firstName.length()>2) {
            firstName = firstName.substring(firstName.length()-2);
        } 
        if (lastName.length()>3) {
            lastName = lastName.substring(0,3);
        }
        return firstName + " " + lastName;
    }
    
}
