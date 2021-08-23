package comp1140.ass2;

/** Player interface specifies shared behaviours between Human and AI Players */
public interface Player {
    /** method for a player to make their move */
    void playMove();
    /** color of the players dice */
    void setColor(char color);
    /** Returns color of the player's dice */
    char getColor();
}

/** class for Human players that incorporates user input to make moves */
class HumanPlayer implements Player {

    /** color of the human player's dice */
    private char color;

    public void setColor(char color) {
        this.color = color;
    }

    public char getColor() {
        return this.color;
    }

    public void playMove() {

    }

}

/** class for AI; uses heuristic/algorithmic evaluation to determine moves */
class AIPlayer implements Player {

    /** color of the AI's dice */
    private char color;

    public void setColor(char color) {
        this.color = color;
    }

    public char getColor() {
        return this.color;
    }

    public void playMove() {

    }

}