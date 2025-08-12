
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;

public class HangmanGraphicsProgram extends GraphicsProgram
{
    /** Width and height of application window in pixels */
    public static final int APPLICATION_WIDTH = 800;
    public static final int APPLICATION_HEIGHT = 500;
    private static final int WIDTH = APPLICATION_WIDTH;
    private static final int HEIGHT = APPLICATION_HEIGHT;
    
    private static final int PUZZLE_Y_OFFSET = 100;
    private static final int GUESSED_LETTERS_X_OFFSET = 50;
    private static final int GUESSED_LETTERS_Y_OFFSET = 300;
    
    private static final int GALLOW_WIDTH = 100;
    private static final int GALLOW_HEIGHT = 175; 
    
    private static final int LINE_THICKNESS = 1;
    
    private static final int HEAD_RADIUS = 50;
    private static final int BODY_HEIGHT = 75;
    private static final int LIMB_LENGTH = 25;
    
    private GLabel puzzleLabel;
    private GLabel lettersGuessedLabel;
    private GLabel loseLabel;
    private GLabel winLabel;
    private HangmanGame game;
    private GLabel wordLabel;
    private GLabel phraseLabel;
    private String wordOrPhrase;
    private boolean waitingForSelection;
        
    public void run()
    {
        setSelectScreen();
        waitForSelection();
        setUpGame();  
        setGallows();
        while (game.getGuessesLeft()>0 && !game.getPuzzle().equals(game.getActualAnswer())) {
            pause(50);
        }
        endGame();
    }
    
    public void setUpGame() {
        game = new HangmanGame(wordOrPhrase);
        puzzleLabel = new GLabel(game.getPuzzle());
        int fontSize = 64;
        puzzleLabel.setFont("Monospaced-plain-"+fontSize);
        // the while loop below makes the puzzle as large as possible so that it fits
        while(puzzleLabel.getWidth()>WIDTH)
        {
            fontSize--;
            puzzleLabel.setFont("*-*-"+fontSize);
        }
        puzzleLabel.setLocation((WIDTH-puzzleLabel.getWidth())/2, PUZZLE_Y_OFFSET);
        add(puzzleLabel);
 
        lettersGuessedLabel = new GLabel("Letters guessed: ", GUESSED_LETTERS_X_OFFSET, GUESSED_LETTERS_Y_OFFSET);
        lettersGuessedLabel.setFont("Sansserif-Plain-18");
        lettersGuessedLabel.setColor(Color.red);
        add(lettersGuessedLabel);
    }
    
    public void setSelectScreen() {
        GLabel selectAGame = new GLabel("Select a game",0,0);
        selectAGame.setFont("Arial-plain-56");
        selectAGame.setLocation(APPLICATION_WIDTH/2-selectAGame.getWidth()/2, APPLICATION_HEIGHT/4);
        add(selectAGame);
        wordLabel = new GLabel("Word", 0,0);
        wordLabel.setFont("Arial-plain-36");
        wordLabel.setLocation(APPLICATION_WIDTH/4-wordLabel.getWidth()/2, APPLICATION_HEIGHT*0.75-wordLabel.getHeight()/2);
        add(wordLabel);
        phraseLabel = new GLabel("Phrase", 0,0);
        phraseLabel.setFont("Arial-plain-36");
        phraseLabel.setLocation(APPLICATION_WIDTH*0.75-wordLabel.getWidth()/2, APPLICATION_HEIGHT*0.75-wordLabel.getHeight()/2);
        add(phraseLabel);
    }
    
    public void waitForSelection() {
        waitingForSelection = true;
        while (waitingForSelection) {
            pause(50);
        }
    }
    
    public void endGame() {
        if(game.getGuessesLeft() == 0 ) {
            setLoseScreen();
        }else {
            setWinScreen();
        }
    }
    
    public void setLoseScreen() {
        puzzleLabel.setText(game.getActualAnswer());
        loseLabel = new GLabel("You Lose.", 0,0);
        loseLabel.setColor(Color.red);
        loseLabel.setFont("Arial-Bold-75");
        loseLabel.setLocation(APPLICATION_WIDTH/2-loseLabel.getWidth()/2, APPLICATION_HEIGHT/2.5);
        add(loseLabel);
    }
    
    public void setWinScreen(){
        winLabel = new GLabel("You Win!", 0,0);
        winLabel.setColor(Color.green);
        winLabel.setFont("Arial-Bold-75");
        winLabel.setLocation(APPLICATION_WIDTH/2-winLabel.getWidth()/2, APPLICATION_HEIGHT/2.5);
        setSmile();
        add(winLabel);
    }
    
    public void setGallows() {
        GRect base = new GRect(APPLICATION_WIDTH*0.75, APPLICATION_HEIGHT*0.9, GALLOW_WIDTH, LINE_THICKNESS);
        add(base);
        GRect pole = new GRect(APPLICATION_WIDTH * 0.75 + base.getWidth()/2-LINE_THICKNESS/2, APPLICATION_HEIGHT *0.9-GALLOW_HEIGHT, LINE_THICKNESS, GALLOW_HEIGHT);
        add(pole);
        GRect top = new GRect(APPLICATION_WIDTH * 0.75 -base.getWidth()/2 , APPLICATION_HEIGHT *0.9-GALLOW_HEIGHT, GALLOW_WIDTH, LINE_THICKNESS);
        add(top);
        GRect noose = new GRect(top.getX(), top.getY(), LINE_THICKNESS, GALLOW_HEIGHT/8);
        add(noose);
    }
    
    public void setHead() {
        GOval head = new GOval(APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2-HEAD_RADIUS/2 + LINE_THICKNESS/2, (APPLICATION_HEIGHT *0.9)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8, HEAD_RADIUS,HEAD_RADIUS);
        add(head);
    }
    
    public void setBody() {
        GRect body = new GRect(APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2, (APPLICATION_HEIGHT *0.9)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8 + HEAD_RADIUS, LINE_THICKNESS, BODY_HEIGHT);
        add(body);
        body.setFilled(true);
    }
    
    public void setLeftArm() {
        GLine leftArm = new GLine(APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2, (APPLICATION_HEIGHT *0.9)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8 + HEAD_RADIUS, (APPLICATION_WIDTH * 0.75) - (GALLOW_WIDTH/2)-LIMB_LENGTH*0.8, (APPLICATION_HEIGHT)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8 + HEAD_RADIUS*1.25 - LIMB_LENGTH * 0.8);
        add(leftArm);
    }
    
    public void setRightArm() {
        GLine rightArm = new GLine(APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2+LINE_THICKNESS, (APPLICATION_HEIGHT *0.9)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8 + HEAD_RADIUS, APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2+LIMB_LENGTH*0.8, APPLICATION_HEIGHT -GALLOW_HEIGHT + GALLOW_HEIGHT/8 + HEAD_RADIUS*1.25 - LIMB_LENGTH * 0.8);
        add(rightArm);
    }
    
    public void setLeftLeg() {
        GLine leftLeg = new GLine(APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2, (APPLICATION_HEIGHT *0.9)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8 + HEAD_RADIUS+BODY_HEIGHT, APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2-LIMB_LENGTH*0.8, APPLICATION_HEIGHT/2+GALLOW_HEIGHT + HEAD_RADIUS * 0.8);
        add(leftLeg);
    }
    
    public void setRightLeg() {
        GLine rightLeg = new GLine(APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2 + LINE_THICKNESS, (APPLICATION_HEIGHT *0.9)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8 + HEAD_RADIUS+BODY_HEIGHT, APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2+LIMB_LENGTH*0.8 + LINE_THICKNESS, APPLICATION_HEIGHT/2+GALLOW_HEIGHT + HEAD_RADIUS * 0.8 );
        add(rightLeg);
    }
    
    public void setFrown(){
        GImage frown = new GImage("Frown.jpg", APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2-HEAD_RADIUS/2 + LINE_THICKNESS/2, (APPLICATION_HEIGHT *0.9)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8);
        frown.scale(0.127, 0.127);
        add(frown);
    }
    
    public void setSmile() {
        GImage smile = new GImage("Smile.jpg", APPLICATION_WIDTH * 0.75 -GALLOW_WIDTH/2-HEAD_RADIUS/2 + LINE_THICKNESS/2, (APPLICATION_HEIGHT *0.9)-(GALLOW_HEIGHT) + GALLOW_HEIGHT/8);
        smile.scale(0.145, 0.145);
        add(smile);
    }
    
    public void addHangmanBody(int part) {
        switch(part){
            case 6:
                setHead();
                break;
            case 5:
                setBody();
                break;
            case 4:
                setLeftArm();
                break;
            case 3:
                setRightArm();
                break;
            case 2:
                setLeftLeg();
                break;
            case 1:
                setRightLeg();
                break;
            case 0:
                setFrown();
                break;
        }
    }
    
    public void keyPressed(KeyEvent event)
    {
        String letter = KeyEvent.getKeyText(event.getKeyCode()).toUpperCase();
        if(game !=null) {
            if(game.makeGuess(letter)) {
                puzzleLabel.setText(game.getPuzzle());
            } else {
                addHangmanBody(game.getGuessesLeft());
            }
            lettersGuessedLabel.setText(game.getLettersGuessed());
            if(game.getGuessesLeft() ==0) {
                game = null;
            }
        }
    }
    
    public void mouseClicked(MouseEvent event) {
        if(waitingForSelection) {
            if(getElementAt(event.getX(), event.getY()) == wordLabel){
                removeAll();
                waitingForSelection = false;
                wordOrPhrase = "word";
            }
            
            if(getElementAt(event.getX(), event.getY()) == phraseLabel) {
                removeAll();
                waitingForSelection = false;
                wordOrPhrase = "phrase";
            }
        }
    }


    
}
