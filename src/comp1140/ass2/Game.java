package comp1140.ass2;

public abstract class Game {
    private int boardLength;
    private int boardHeight;

    /** An array storing all the dice on the board; empty spaces are null */
    private Die[][] boardArray = new Die[this.boardLength][this.boardHeight];

    /** The color of the player whose turn it is; encoded as 'w' or 'b' */
    private char turn;

    /** The players that are playing each colour; set based on input at the
     * start of the game */
    private Player whitePlayer;
    private Player blackPlayer;

    /** Set up the board for the start of the game;
     * called by the constructor of Pur and Contra */
    public void initialiseBoard() {}

    /** Sets up the board according to a string encoding */
    public void initialiseBoard(String initialState) {}

    /** Proceed with this turn of the game, which involves playing
     * whatever steps and moves and running whatever checks are
     * required based on the variant of the game, then changing
     * to the other player's turn */
    public abstract void playTurn();

    /** Check if the game is over according to the variant's rules */
    public abstract boolean isGameOver();

    /** If the game is over, determine who won according to the variant's
     * rules and return either the color that won, or 'd' for draw */
    public abstract char winner();

    /** Convert to string encoding */
    public String convertToStringEncoding() { return ""; }

    /** Return an array of locations that can be moved to by
     * the player whose color is specified */
    public abstract Location[] availableMoves(char color);
}

class Pur extends Game {
    /** Begin a new Pur game */
    public Pur() {}

    public Pur(String startState) {}

    public void playTurn() {}

    /** Given the location of a die on the board and a move
     * encoded as a series of steps, apply it to the board
     * if that dice exists and the moves are valid */
    public void applyMove(Location dieLoc, String steps) {}

    /** Given a die location and a tip step encoded as a character
     * describing the direction of the step ('f' for forward,
     * 'l' for right, etc.), apply that step if the die exists
     * and the step is valid */
    public void applyTipStep(Location dieLoc, char step) {}

    /** Check if the tip step given to applyTipStep is valid,
     * i.e. check that the tip wouldn't make the die go offboard, etc. */
    public void isValidTipStep(Location dieLoc, char step) {}

    /** Same as applyTipStep but for jump steps */
    public void applyJumpStep(Location dieLoc, char step) {}

    /** Same as for isValidTipStep but for jump steps, i.e.
     * check that there's a die to jump over and no die on the
     * other side that blocks the jump, etc. */
    public void isValidJumpStep(Location dieLoc, char step) {}

    public Location[] availableMoves(char color) {
        return new Location[]{new Location()};
    }

    public boolean isGameOver() { return true; }

    public char winner() { return 'd'; }
}

class Contra extends Game {
    public Contra() {}

    public Contra(String startState) {}

    public void playTurn() {}

    /** Same methods as for Pur */
    public void applyTipStep(Location dieLoc, char step) {}

    public void isValidTipStep(Location dieLoc, char step) {}

    /** Given the location of the attacking die, work
     * through the associated battles and remove any
     * dice necessary */
    public void initiateBattle(Location attackerDieLoc) {}

    public Location[] availableMoves(char color) {
        return new Location[]{new Location()};
    }

    public boolean isGameOver() { return true; }

    public char winner() { return 'd'; }
}

