package Math_examples_2022;

import acm.program.*;

public class ChangeMaker extends ConsoleProgram
{

    public void run()
    {
        double cost = readDouble("Enter the cost of the item: ");
        double paid = readDouble("Enter the amount paid: ");
        if (paid < cost) {
            println("you broke bitch");
        } else {
            double difference = paid-cost;
            int totalChange = (int)(difference*100);
            int dollars = totalChange/100;
            totalChange %= 100;
            int quarters = totalChange/25;
            totalChange %=25;
            int dimes = totalChange/10;
            totalChange %=10;
            int nickels = totalChange/5;
            int pennies = totalChange %5;
            println("your change is: " + dollars + " dollars, " + quarters + " quarters, " + dimes + " dimes, " +
                    nickels + " nickels, and " + pennies + " pennies.");
        }
        
        
    }


}
