
import acm.program.*;

public class PalindromeChecker extends ConsoleProgram
{
    private static final String alphabet = "abcdefghijklmnopqrstuvwxyz";
    
    public void run()
    {
        while (true) {
            String word = readLine("Enter a word: ");
            if(isPalindrome(word) == true) {
                println("That is a palindrome");
            } else {
                println("That is not a palindrome");
            }
        }
    }
    
    public String getOnlyLetters(String str) {
        String result = "";
        str = str.toLowerCase();
        for (int i = 0; i<str.length(); i++) {
            String ch = str.substring(i, i+1);
            if(alphabet.indexOf(ch) > -1) {
                result = result + ch;
            }
        }
        return result;
    }
    public boolean isPalindrome(String str) {
        str = getOnlyLetters(str);
        for(int i =0; i < str.length()/2; i++) {
            String start = str.substring(i, i+1);
            String end = str.substring(str.length()-i-1 , str.length()-i);
            if(start.equals(end)) {
                
            }else {
                return false;
            }
        }
        return true;
    }
}
