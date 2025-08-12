package Math_examples_2022;


import acm.program.*;

public class QuadraticFormula extends ConsoleProgram
{
    public double negQuadFormula(double a,double b, double c) {
        return (b - Math.sqrt(Math.pow(b,2)-4*a*c))/2*a;
    }
    public double posQuadFormula(double a,double b, double c) {
        return (b + Math.sqrt(Math.pow(b,2)-4*a*c))/2*a;
    }
    public void run()
    {
        double a = readDouble("Enter a: ");
        double b = readDouble("Enter b: ");
        double c = readDouble("Enter c: ");
        
        double root1 = negQuadFormula(a,b,c);
        double root2 = posQuadFormula(a,b,c);
        
        println("Your roots are " + root1 + " and " + root2);
    }

}
