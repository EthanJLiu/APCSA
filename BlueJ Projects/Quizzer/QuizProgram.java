
import acm.program.*;
import java.util.ArrayList;
public class QuizProgram extends ConsoleProgram
{

    public void run()
    {
        ArrayList<Question> questions = new ArrayList<Question>();
        for(int i = 0; i<10; i++) {
            double num = Math.random();
            if(num < 1.0/4)
                questions.add(new FavoriteQuestion());
            else if(num<2.0/4)
                questions.add(new ArithmeticQuestion());
            else if(num<3.0/4)
                questions.add(new StateCapitalQuestion());
            else
                questions.add(new SimpleDerivativeQuestion());
        }
        
        int score = 0;
        for(int i = 0; i<questions.size(); i++) {
            println(questions.get(i).getPrompt());
            String answer = readLine("Your answer?");
            if(questions.get(i).isCorrect(answer)){
                score++;
                println("Correct!");
            } else {
                println("Wrong.");
                println("The correct answer was " + questions.get(i).getCorrectAnswer() + ".");
            }
        }
        
        println("Your score was " + score + "/" + questions.size() + ".");
    }

}
