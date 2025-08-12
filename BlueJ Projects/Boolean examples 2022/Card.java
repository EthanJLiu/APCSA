

public class Card
{
    private int suit; //[0,3]
    private int rank; // [0,12]
    
    
    
    public Card(int startingSuit, int startingRank)
    {
        suit = startingSuit;
        rank = startingRank;
    }
    
    public String getSuit() {
        if(suit ==0)
            return "Spades";
        else if (suit == 1)
            return "Hearts";
        else if (suit == 2)
            return "Diamonds";
        else 
            return "Clubs";
    }
    
    
    public String getRank() {
        if(suit ==0)
            return "Ace";
        else if (rank<10){
            return String.valueOf(rank);
        } else if (rank == 10) {
            return "Jack";
        } else if(rank == 11){
            return "Queen";
        } else {
            return "King";
        }
    }   
    public String toString() {
        return getRank() + " of " + getSuit();
    }

}
