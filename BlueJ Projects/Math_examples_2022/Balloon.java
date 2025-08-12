package Math_examples_2022;



public class Balloon
{
    private static final double MAX = 8000000;
    
    private double radius;
    private boolean popped;
    
    public Balloon()
    {
        radius = 0;
        popped = false;
    }
    
    public void addAir(double amount) {
        
        if(popped == false) {
            double vol = getVolume();
            vol += amount;
            if(vol<MAX){
                radius = Math.pow(3*vol/(4*Math.PI),1.0/3);
            } else {
                popped = true;
                radius = 0;
            }
        }
    }
    
    public double getRadius() {
        return radius;
    }
    
    public double getSurfaceArea() {
        return 4 * Math.PI * Math.pow(radius,2);
    }
    
    public double getVolume() {
        return 4.0/3 * Math.PI*Math.pow(radius,3);
    }
    
    public boolean isPopped() {
        return popped;
    }
    
}
