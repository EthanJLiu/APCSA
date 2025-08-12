

public class Student extends Person
{

    public Student(String initialName)
    {
        super(initialName);
    }
    
    public void doWork(double hours) {
        System.out.println(getName() + " completed " + (2*hours) + " homework assignments.");
    }
    
    public boolean doesComplainAboutTests() {
        return true;
    }
    
}
