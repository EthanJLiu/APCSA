

public class Dog
{
    //private instance variables
    private String name;
    private int idNumber;
    
    //private STATIC(borg) variables
    private static int nextAvailableID = 100;
    
    public Dog(String name)
    {
        this.name = name;
        this.idNumber = Dog.nextAvailableID;
        Dog.nextAvailableID++;
    }
    
    public String getName() {
        return name;
    }
    
    public int getID() {
        return idNumber; //Will not compile if static because a static method 
                        //can't refer to an instance variable
    }
    
    public static boolean isHappyToSeeYou() {
        return true;
    }
}
