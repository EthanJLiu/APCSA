
import acm.program.*;
import java.util.ArrayList;

public class AuthorshipDetection extends ConsoleProgram
{
    private static final String PUNCTUATION = "'!\",;:.-?)([]<>*#\n\t\r ";
    private static final double[] WEIGHT = {11.0, 33.0, 50.0, 0.4, 4.0};
    private AuthorSignature[] authors;

    public void run()
    {
        //loadAuthorSignatures();
        loadAuthorSignatures();
        String filename = readLine("Enter file name: ");
        String fileContents = FileHelper.getFileContents(filename);
        ArrayList<String> sentences = getSentencesFromContents(fileContents);
        ArrayList<String> words = getWordsFromSentence(sentences.get(63));
       
        double avgWordLength = computeAverageWordLength(getAllWordsFromSentences(sentences));
        double wordRatio = computeDifferentWordRatio(getAllWordsFromSentences(sentences));
        double computeHapax = computeHapaxLegmannaRatio(getAllWordsFromSentences(sentences));
        double avgWordsPerSent = computeAverageWordsPerSentence(sentences);
        double complexity = computeSentenceComplexity(sentences);
        println(avgWordLength);
        println(wordRatio);
        println(computeHapax);
        println(avgWordsPerSent);
        println(complexity); 
        
        println(getWinner(filename, avgWordLength, wordRatio, computeHapax, avgWordsPerSent, complexity));
    }

    private String getWinner(String filename, double avgWordLength, double wordRatio, double computeHapax, double avgWordsPerSent, double complexity) {
        AuthorSignature unknown = new AuthorSignature(filename, avgWordLength, wordRatio, computeHapax, avgWordsPerSent, complexity);
        double[] scores = new double[authors.length];
        for(int i = 0; i<authors.length; i++) {
            scores[i] = computeScore(unknown, authors[i]);
        }
        
        double min = scores[0];
        String winner = authors[0].getAuthorName();
        for(int i = 0; i< scores.length; i++) {
            if(scores[i] < min) {
                min= scores[i];
                winner = authors[i].getAuthorName();
            }
        }
        return "Predicted Author = "+ winner;
        
    }
    // you'll do tasks #2 through #12 here
    private ArrayList<String> getSentencesFromContents(String fileContents){
        ArrayList<String> result = new ArrayList<String>();
        int index = 0;
        for(int i = 0; i< fileContents.length()-1; i++){
            if (fileContents.substring(i, i+1).equals(".") || fileContents.substring(i, i+1).equals("?") || fileContents.substring(i, i+1).equals("!")){
                result.add(fileContents.substring(index,i));
                index = i+1;
            }
        }
        return result;
    }

    private ArrayList<String> getWordsFromSentence (String sentence)
    {
        ArrayList<String> result = new ArrayList<String>();
        int index = 0;
        for(int i = 0; i< sentence.length(); i++){
            if (sentence.substring(i, i+1).equals(" ")){
                String cleanedWord = clean(sentence.substring(index, i)); 
                if(cleanedWord.length() > 0)
                    result.add(cleanedWord);
                index = i + 1;
            }
        }
        String cleanedWord = clean(sentence.substring(index));
        if(cleanedWord.length() > 0) 
            result.add(cleanedWord);
        return result;
    }

    private ArrayList<String> getAllWordsFromSentences (ArrayList<String> sentences)
    {
        ArrayList<String> result = new ArrayList<String>();
        int index = 0;
        for(String sentence : sentences){
            ArrayList<String> words = getWordsFromSentence(sentence);
            for (String word : words)
                result.add(word);          
        }
        return result;
    }
    
    private double computeAverageWordLength(ArrayList<String> words) {
        int totalLetters = 0;
        int totalWords = 0;
        for(String word : words) {
            totalLetters += word.length();
            totalWords++;
        }
        return 1.0*totalLetters/totalWords;
    }
    
    private double computeDifferentWordRatio(ArrayList<String> words) {
        ArrayList<String> uniqueWords = new ArrayList<String>();
        for(String word : words) {
            if(uniqueWords.indexOf(word) == -1) {
                uniqueWords.add(word);
            }
        }
        return 1.0 * uniqueWords.size()/words.size();
    }
    private double computeHapaxLegmannaRatio(ArrayList<String> words) {
        ArrayList<String> wordsThatAppearAtLeastOnce = new ArrayList<String>();
        ArrayList<String> wordsThatAppearAtLeastTwice = new ArrayList<String>();
        for(String word : words) {
            if(!wordsThatAppearAtLeastOnce.contains(word)) {
                wordsThatAppearAtLeastOnce.add(word);
            }
            else if(!wordsThatAppearAtLeastTwice.contains(word)) {
                wordsThatAppearAtLeastTwice.add(word);
            }
        }
        
        return 1.0*(wordsThatAppearAtLeastOnce.size() - wordsThatAppearAtLeastTwice.size())/ words.size();
    }
    
    private double computeAverageWordsPerSentence(ArrayList<String> sentences) {
        int totalWords = 0;
        
        for(String sentence : sentences) {
            int numWordsInSentence = getWordsFromSentence(sentence).size();
            totalWords += numWordsInSentence;
        }
        return 1.0* totalWords/ sentences.size();
    }
    
    private double computeSentenceComplexity(ArrayList<String> sentences) {
        int totalPhrases = 0;
        for(String sentence: sentences) {
            for(int i = 0; i<sentence.length()-1; i++) {
                if(sentence.substring(i, i+1).equals(";") || 
                sentence.substring(i, i+1).equals(",") ||
                sentence.substring(i, i+1).equals(":"))
                    totalPhrases++;
                
            }
        }
        return 1.0* totalPhrases/sentences.size() + 1;
    }
    
    private double computeScore(AuthorSignature first, AuthorSignature second) {
        double wordLengthScore = Math.abs(first.getAverageWordLength()-second.getAverageWordLength()) * 11;
        double wordRatioScore = Math.abs(first.getDifferentWordRatio() - second.getDifferentWordRatio()) * 33;
        double hapaxScore = Math.abs(first.getHapaxRatio() - second.getHapaxRatio()) * 50;
        double wordsPerSentenceScore = Math.abs(first.getAverageWordsPerSentance() - second.getAverageWordsPerSentance()) * 0.4;
        double complexityScore = Math.abs(first.getAveragePhrazesPerSentence() - second.getAveragePhrazesPerSentence()) * 4;
        
        return wordLengthScore + wordRatioScore + hapaxScore 
                + wordsPerSentenceScore + complexityScore;
    }
    
    private String clean(String word) {
        word = word.toLowerCase();
        if(word.length() == 0) 
            return "";
        while (PUNCTUATION.indexOf(word.substring(0,1)) != -1) {
            word = word.substring(1);
            if(word.length() == 0) 
                return "";
        }
        while (PUNCTUATION.indexOf(word.substring(word.length()-1)) != -1) {
            word = word.substring(0, word.length()-1);
        }
        return word;
    }
    
    
    // I wrote this method for you
    private void loadAuthorSignatures()
    {
        authors = new AuthorSignature[13];
        authors[0] = new AuthorSignature("Agatha Christie", 4.40212537354, 0.103719383127, 0.0534892315963, 10.0836888743, 1.90662947161);
        authors[1] = new AuthorSignature("Alexandre Dumas", 4.38235547477, 0.049677588873, 0.0212183996175, 15.0054854981, 2.63499369483);
        authors[2] = new AuthorSignature("Brothers Grimm", 3.96868608302, 0.0529378997714, 0.0208217283571, 22.2267197987, 3.4129614094);
        authors[3] = new AuthorSignature("Charles Dickens", 4.34760725241, 0.0803220950584, 0.0390662700499, 16.2613453121, 2.87721723105);
        authors[4] = new AuthorSignature("Douglas Adams", 4.33408042189, 0.238435104414, 0.141554321967, 13.2874354561, 1.86574870912);
        authors[5] = new AuthorSignature("Emily Bronte", 4.35858972311, 0.089662598104, 0.0434307152651, 16.1531664212, 2.93439550141);
        authors[6] = new AuthorSignature("Fyodor Dostoevsky", 4.34066732195, 0.0528571428571, 0.0233414043584, 12.8108273249, 2.16705364781);
        authors[7] = new AuthorSignature("James Joyce", 4.52346300961, 0.120109917189, 0.0682315429476, 10.9663296918, 1.79667373227);
        authors[8] = new AuthorSignature("Jane Austen", 4.41553119311, 0.0563451817574, 0.02229943808, 16.8869087498, 2.54817097682);
        authors[9] = new AuthorSignature("Lewis Caroll", 4.22709528497, 0.111591342227, 0.0537026953444, 16.2728740581, 2.86275565124);
        authors[10] = new AuthorSignature("Mark Twain", 4.33272222298, 0.117254215021, 0.0633074228159, 14.3548573631, 2.43716268311);
        authors[11] = new AuthorSignature("Sir Arthur Conan Doyle", 4.16808311494, 0.0822989796874, 0.0394458485444, 14.717564466, 2.2220872148);
        authors[12] = new AuthorSignature("William Shakespeare", 4.16216957834, 0.105602561171, 0.0575348730848, 9.34707371975, 2.24620146314);
    }

}
