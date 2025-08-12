
import acm.program.*;

public class ArrayOfStudents extends ConsoleProgram
{

    public void run()
    {
        String[] students;
        students = new String[21];
        initializeStudents(students);
        String[] newStr = new String[9];
        newStr = students;
        print(newStr[2]);
        println(students[0].substring(3,5) + //mo
                students[10].substring(7,9) + //rr
                students[9].substring(1,3)); //is
                
        double d = 1;
        int integer = 2;
        d += integer;
        println(d/2);
        /*
        if (students[12].length() > students[6].length())
            println(students[3]);
        else
            println(students[15]);//do this
            
        for(int i = 0; i<students.length; i ++) {
            
            println(students[i]);
        } 
        for(int i = 0; i<students.length; i++) {
            if(students[i].toLowerCase().indexOf("e") != -1 ) 
                println(students[i]);
        }
        int studentsWithK = 0;
        for(int i = 0; i<students.length; i++) {
            
            if(students[i].toLowerCase().indexOf("k") != -1 ) {
                studentsWithK++;
                
            }
        }
        println(studentsWithK);
        */
        String champion = students[0];
        for (int i = 1; i<students.length; i++) {
            if(students[i].length() > champion.length()) {
                champion = students[i];
            }
        }
        println(champion);
        
    }
    public void initializeStudents(String[] students)
    {
        students[0] = "Redmond Averbuck";
        students[1] = "Natasha Bamdad";
        students[2] = "Ariv Bhatnagar";
        students[3] = "Tina Chen";
        students[4] = "Neal Chopra";
        students[5] = "Marty Freeland";
        students[6] = "Kate Garlinghouse";
        students[7] = "Anneka Goel";   
        students[8] = "Yana Gulati";
        students[9] = "Vishnu Kagolanu";
        students[10] = "Nick Karros";
        students[11] = "Ethan Liu";
        students[12] = "Christina Long";
        students[13] = "Tynan Macaluso";
        students[14] = "Trent Melinauskas";
        students[15] = "Lily Pelham Burn";
        students[16] = "Thalia Stavropoulos";
        students[17] = "William Swart";
        students[18] = "Roshan Taneja";
        students[19] = "Naomi Watson";
        students[20] = "William Yen";
    }
    
    
}
