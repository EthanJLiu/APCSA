import java.util.ArrayList;
import acm.program.*;

public class Bogglish extends ConsoleProgram
{
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPRSTUVWXYZ";

    public void run()
    {
        setFont("*-*-24");
        String[][] board = new String[5][5];
        // version 0.1, 0.2, and 0.5 here
        String letters = ALPHABET;
        for(int r = 0; r< board.length; r++) {
            for (int c = 0; c<board[0].length; c++) {
                int index = (int)(Math.random() * letters.length());
                board[r][c] = letters.substring(index, index+1);
                letters = letters.substring(0, index) + letters.substring(index + 1);
            }
        }
        printBoard(board);
        String word = readLine("Enter a word: ");
        while(word.length() > 0) {
            if(checkWord(word, board)) 
                println("Yes, " + word + " is a good word.");
            else
                println("No, " + word + " is not a good word.");
            word = readLine("Enter a word: ");
        }
        ArrayList<String> words =  Dictionary.getAllWords();
        for(String w : words) {
            if(checkWord(w,board))
                println(w);
        }
    }
    
    public void printBoard(String[][] board) {
        for(int r = 0; r<board.length; r++) {
            for(int c = 0; c<board[0].length; c++) {
                print(board[r][c]);
                
            }
            println();
        }
    }

    /** Returns true if the word is "contained" somewhere in the board,
     *  following our "Bogglish" rules, false otherwise.
     *  @param word the word to check
     *  @param board the Bogglish board
     *  @return true if the word is in the board, false otherwise.
     */
    private boolean checkWord(String word, String[][] board)
    {
        word = word.toUpperCase();
        
        if(word.length() < 3) 
            return false;
        for(int i = 0; i<word.length()-1; i++) {
            String first = word.substring(i, i+1);
            String second = word.substring(i+1, i+2);
            Position a = getLetterPosition(first, board);
            Position b = getLetterPosition(second, board);
            if(Math.abs(a.getRow() - b.getRow()) > 1 || Math.abs(a.getCol() - b.getCol()) > 1)
                return false;
        }
        return true;
    }

    /** Returns the Position of where the letter is in the board
     *  Note that this returns a Position, which is a class you wrote.
     *  @param letter a String of length 1 representing the letter
     *  @param board the Bogglish board
     *  @return the Position of the letter, or null if it is not there 
     */
    private Position getLetterPosition(String letter, String[][] board)
    {
        // version 0.3 here
        for(int  r =0; r<board.length; r++) {
            for(int c = 0; c<board[0].length; c++) {
                if(board[r][c].equals(letter)) 
                    return new Position(r, c);
            }
        }
        return new Position(-100, -100);
    }

}
