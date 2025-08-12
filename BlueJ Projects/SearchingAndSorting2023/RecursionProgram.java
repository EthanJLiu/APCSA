
import acm.program.*;

public class RecursionProgram extends ConsoleProgram
{

    public void run()
    {
        int num = factorial(31);
        println(num);
        println(fact(31));
    }
    
    public int factorial(int n) {
        if(n < 2) 
            return 1;
        else
            return n*(factorial(n-1));
        
    }
    
    public int fact(int n) {
        int result = 1;
        for (int i = 1; i<=n; i++) {
            result *=i;
        }
        return result;
    }
}
