
import acm.program.*;

public class LeapYearProgram extends ConsoleProgram
{

    public void run()
    {
        int year = readInt("Enter a year: ");
        while (year>0) {
            if (isLeap(year)) {
                println("That is a leap year!");
            } else {
                println("That is not a leap year.");
            }
            year = readInt("Enter a year: ");
        }
        println("Goodbye");
    }
    
    public boolean isLeap(int year) {
        return year%4 == 0 && year%100 != 0 || year%400 == 0;
    }

}
