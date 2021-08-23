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


    /** set up the board for the start of the game;
     * called by the constructor of Pur and Contra */
    public void initialiseBoard() {}

    /** given a move (encoded as a series of steps) */
    public void applyMove() {

    }

    public void applyStep() {

    }

    public boolean isGameOver() {
        return false;
    }

    public Location[] availableMoves() {
        return new Location[]{new Location()};
    }

}

class Pur extends Game {

}

class Contra extends Game {

    public void initiateBattle() {

    }
}

