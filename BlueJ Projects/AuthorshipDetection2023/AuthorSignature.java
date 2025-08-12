
public class AuthorSignature
{ 
    // declare private instance variables here
    private String name;
    private double wordLength;
    private double wordRatio;
    private double hapaxRatio;
    private double wordsPerSentence;
    private double phrasesPerSentence;

    public AuthorSignature(String authorName, double avgWordLength,
    double differentWordRatio, double hapaxRatio, double avgWordsPerSentence, double avgPhrasesPerSentence )
    {
        name = authorName;
        wordLength = avgWordLength;
        wordRatio = differentWordRatio;
        this.hapaxRatio = hapaxRatio;
        wordsPerSentence = avgWordsPerSentence;
        phrasesPerSentence = avgPhrasesPerSentence;
    }

    public String getAuthorName(){
        return name;
    }

    public double getAverageWordLength(){
        return wordLength;
    }

    public double getDifferentWordRatio(){
        return wordRatio;
    }

    public double getHapaxRatio(){
        return hapaxRatio;
    }

    public double getAverageWordsPerSentance(){
        return wordsPerSentence;
    }

    public double getAveragePhrazesPerSentence(){
        return phrasesPerSentence;
    }
}
