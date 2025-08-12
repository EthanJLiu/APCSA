
import acm.program.*;

public class WhatAreTheStringMethods extends ConsoleProgram
{

    public void run()
    {
        String name = "Macaluso";
        
        
        println(name.length()); //prints number of characters
        println(name.substring(2,5)); //characters on [2, 5)
         // from 6 to the end
        //println(name.substring(4,27)); out of bounds error
        println(name.indexOf("c")); //2
        println(name.indexOf("a")); //1
        println(name.substring(90));
        println(name.indexOf("w")); //-1, same for anything not in the string
        println(name.indexOf("us")); //5, the index where "us" starts
        
        
    }

}
