

public class FavoriteQuestion implements Question
{
    private String category;
    
    public FavoriteQuestion()
    {
        String[] categories = {"animal", "color", "Ice cream flavor", "Taylor Swift Song", "movie"};
        int index = (int)(Math.random() * categories.length);
        category = categories[index];
    }
     
    public String getPrompt() {
        return "What is your favorite " + category + "?";
    }
    public String getCorrectAnswer() {
        return "um, whatever you want";
    }
    public boolean isCorrect(String response) {
        return true;
    }
}
