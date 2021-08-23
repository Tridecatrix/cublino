package comp1140.ass2;

public class Game {

    /** An array storing all the dice on the board */
    private Die[][] boardArray = new Die[7][7];
    /** The color of the player whose turn it is; encoded as 'w' or 'b' */
    private char turn;
    /** The players that represents each color*/
    private Player whitePlayer;
    private Player blackPlayer;

    public Game() {

    }

    public void initialiseBoard() {

    }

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

