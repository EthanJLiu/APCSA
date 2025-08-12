

public class SimpleDerivativeQuestion implements Question
{
    private int coeff;
    private int exponent;
    public SimpleDerivativeQuestion()
    {
        coeff = (int)(Math.random() * 20) + 1;
        exponent = (int)(Math.random() * 20) + 1;
    }
    
    public String getPrompt() {
        if(exponent == 1 && coeff == 1)
            return "What is the derivative of x?";
        else if(exponent ==1)
            return "What is the derviative of " + coeff + "x?";
        else if(coeff == 1)
            return "What is the derivative of x^" + exponent;
        else
            return "What is the derivative of " + coeff+"x^" + exponent+"?";
    }
    public String getCorrectAnswer(){
        if(exponent == 1) 
            return coeff + "";
        else if(exponent == 2)
            return (coeff*exponent) + "x";
        else
            return (coeff * exponent) + "x^" + (exponent-1);
    }
    public boolean isCorrect(String response){
        return getCorrectAnswer().equals(response);
    }

}
