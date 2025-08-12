
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;
import javax.swing.*;

public class RackoGraphicsProgram extends GraphicsProgram
{
    // constants for graphics layout
    private static final int WINDOWSIZE = 500;
    private static final int OFFSET = 20;  // offset from all edges of screen
    private static final int CARDHEIGHT = 40;
    private static final int MINCARDWIDTH = 60;
    
    

    // these are all constants for the private instance variable gameState
    private static final int GAME_OVER = -1;
    private static final int PICK_DECK_OR_DISCARD = 0;
    private static final int PICK_CARD_FROM_HAND = 1;
    private static final int WAITING_FOR_COMPUTER_MOVE = 2; 

    // private instance variables
    private RackoGame game;
    private ComputerPlayer computer;
    private int gameState;  // will be one of four constants above
    private JLabel status;  // use status.setText to provide updates of status of game
    private int replacementCardValue;  // the card drawn from either the discard pile or deck
    GLabel deckLabel;
    GImage discardLabel;
    public void run()
    {
        initWindow();
        initVariables();
        drawGraphics();
        // version 0.7
        while(gameState != GAME_OVER) {
            pause(50);
            if(gameState == WAITING_FOR_COMPUTER_MOVE) {
                makeComputerMove();
            }
            
        }
        removeAll();
        if(game.playerWins()) {
            drawWinLabel();
        }
        if(game.computerWins()) {
            drawLoseLabel();
        }
    }

    public void initVariables()
    {
        game = new RackoGame();
        gameState = PICK_DECK_OR_DISCARD;
        computer = new PrettyGoodComputerPlayer();
    }

    public void initWindow()
    {
        setSize(WINDOWSIZE, WINDOWSIZE);
        setTitle("Rack-o");
        status = new JLabel("Your move!  Click on deck or discard pile.");
        add(status, NORTH);
    }
    
    public void drawDeckLabel() {
       deckLabel = new GLabel("Deck",OFFSET, WINDOWSIZE/3);
       deckLabel.setColor(Color.red);
       deckLabel.setFont("Arial-42");
       GRect fill = new GRect(OFFSET, deckLabel.getY()-deckLabel.getHeight()+OFFSET/2,deckLabel.getWidth(), deckLabel.getHeight());
       fill.setFilled(true);
       Color grey = new Color(192,192,192);
       fill.setColor(grey);
       add(fill);
       add(deckLabel);
    }
    
    public void drawDiscardLabel() {
       discardLabel = getCardForValue(game.peekAtTopCardFromDiscardPile());
       discardLabel.setLocation(OFFSET, WINDOWSIZE /2);
       discardLabel.setColor(Color.blue);
       add(discardLabel);
    }
    
    public void drawPlayerHand() {
       for(int i=0; i<game.getPlayerHand().length; i++)
       {
           int[] hand = game.getPlayerHand();
           GImage numbers = getCardForValue(hand[i]);
           numbers.setLocation(WINDOWSIZE/2, OFFSET + CARDHEIGHT *i);
           
           add(numbers);
       }
    }
    
    public void drawGraphics()
    {
       drawDeckLabel();
       drawDiscardLabel();
       drawPlayerHand();
    }
    
    public void drawWinLabel() {
        GLabel winLabel = new GLabel("You Win!", 0,0);
        winLabel.setColor(Color.green);
        winLabel.setFont("Arial-50-Bold");
        winLabel.setLocation(WINDOWSIZE/2-winLabel.getWidth()/2, WINDOWSIZE/2-winLabel.getHeight()/2);
        add(winLabel);
    }
    
    public void drawLoseLabel() {
        GLabel loseLabel = new GLabel("You Lose.", 0,0);
        loseLabel.setColor(Color.red);
        loseLabel.setFont("Arial-50-Bold");
        loseLabel.setLocation(WINDOWSIZE/2-loseLabel.getWidth()/2, WINDOWSIZE/2-loseLabel.getHeight()/2);
        add(loseLabel);
    }

    public void mouseClicked(MouseEvent event)
    {
        GObject obj = getElementAt(event.getX(), event.getY());
        if(gameState == GAME_OVER || gameState == WAITING_FOR_COMPUTER_MOVE) {
           
        } else if (obj != null && gameState == PICK_DECK_OR_DISCARD){
            if (obj.getColor() == Color.black)
            {
                return;
            }
            if(obj.getColor() == Color.red) {
                replacementCardValue = game.removeTopCardFromDeck();
            } 
            if(obj.getColor() == Color.blue) {
                replacementCardValue = game.removeTopCardFromDiscardPile();
            }
            status.setText("Where do you want to put " + replacementCardValue + "? Click on a card in your hand.");
            gameState = PICK_CARD_FROM_HAND;
        } else if(gameState == PICK_CARD_FROM_HAND){
            if(obj.getColor() != Color.blue && obj.getColor() != Color.red && obj != null) {
                int selected = getValueForCard(obj);
                int index = 0;
                int[] hand = game.getPlayerHand();
                for(int i = 0; i<hand.length; i++) {
                    if(hand[i] == selected) {
                        index = i;
                    }
                }
                game.makeMove(replacementCardValue, index, game.getPlayerHand());
                removeAll();
                drawGraphics();

                if(game.playerWins())
                    gameState = GAME_OVER;
                else {
                    status.setText("Waiting for computer move");
                    gameState = WAITING_FOR_COMPUTER_MOVE;
                }
            }
            
        } else {
            
        }
        
        
    }

    private void makeComputerMove()
    {
        boolean discard = computer.shouldDrawFromDiscardPile(game.peekAtTopCardFromDiscardPile(), game.getComputerHand());
        int computerCard = 0;
        int index = 0;
        pause(1000);

        if(discard) {
            computerCard = game.removeTopCardFromDiscardPile();
            index = computer.getIndexForReplacementCard(computerCard,game.getComputerHand());
            status.setText("The computer picked " + computerCard + " from the discard pile." );
        } else {
            computerCard = game.removeTopCardFromDeck();
            index = computer.getIndexForReplacementCard(computerCard,game.getComputerHand());
            status.setText("The computer picked " + computerCard + " from the deck." );
        }
        pause(1000);
        game.makeMove(computerCard, index, game.getComputerHand());
        removeAll();
        drawGraphics();
        //pause(1000);
        if(game.computerWins())
            gameState = GAME_OVER;
        else {
            gameState = PICK_DECK_OR_DISCARD;
            status.setText("Your move!  Click on deck or discard pile.");
        }
    }
    // helper methods I wrote for you
    private GImage getCardForValue(int cardValue)
    {
        return new GImage("card_"+cardValue+".png");
    }
    
    private int getValueForCard(GObject card)
    {
       return (int)(card.getWidth()-MINCARDWIDTH);
    }

}
