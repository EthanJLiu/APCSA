package Math_examples_2022;


import acm.program.*;

public class DistanceFormula extends ConsoleProgram
{
    public double distance(double a, double b, double c, double d) {
        return Math.sqrt(Math.pow(a-c,2) + Math.pow(b-d,2));
    }
    public void run()
    {
        double x1 = readDouble("Enter x1: ");
        double y1 = readDouble("Enter y1: ");
        double x2 = readDouble("Enter x2: ");
        double y2 = readDouble("Enter y2: ");
        
        double dist = distance(x1, y1, x2, y2);
        println("Distance between these points is " + dist);
    }

}
