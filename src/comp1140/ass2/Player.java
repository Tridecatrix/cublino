package comp1140.ass2;

public class Player {

    /** The color of the player */
    public char color;

    public Player(char color) {
        this.color = color;
    }
}

class HumanPlayer extends Player {

    public HumanPlayer(char color) {
        super(color);
    }
}

class AIPlayer extends Player {

    public AIPlayer(char color) {
        super(color);
    }
}

