

public class Canary extends Bird
{

    public Canary()
    {
        super("canary");
    }
    
    public boolean isInCoalMine() {
        return true;
    }
    
    //overrides the chirp method
    public void chirp() {
        System.out.println("I'm a canary");
    }
}
