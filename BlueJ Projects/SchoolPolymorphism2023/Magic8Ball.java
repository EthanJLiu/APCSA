

public class Magic8Ball implements Advisor
{
    
    public Magic8Ball()
    {
        
    }

    public void giveAdvice(Student student) {
        System.out.println("Hey " + student.getName() + ", you should ask again.");
    }
}
