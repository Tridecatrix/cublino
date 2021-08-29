package comp1140.ass2;

import java.util.HashMap;

// class for representing the dice
public class Die {
    /** HashMap (dictionary) that encodes the value on each face of the die. in the
    constructor, the keys of this map will be initialised to top, bottom, front, etc. */
    private HashMap<String, Integer> faces = new HashMap<>(6);
    /** the colour of the dice (white or black), encoded as either 'w' or 'b' */
    private char color;
    /** location field */
    private Location diceLoc;

    // Note: the die's location on the board may also be a field, but this
    // is already encoded by the indexes its stored at on the board; nevertheless,
    // it may be added as a field later if convenient

    /** Constructor for creating a die of a certain colour initialised to
     * the state it has at the beginning of the game */
    public Die(char color) {}

    /** Constructor for just creating a die */
    public Die(int top, int left, int right, int bottom, int front, int back, char color) {}

    /** Method for permuting the die's faces after a tip
     * (may be renamed to permute()) */
    public void tip(char direction) {}
}
