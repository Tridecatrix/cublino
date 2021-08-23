package comp1140.ass2;

import java.util.HashMap;

// class for representing the dice
public class Die {
    /** HashMap (dictionary) that encodes the value on each face of the die. in the
    constructor, the keys of this map will be initialised to top, bottom, front, etc. */
    private HashMap<String, Integer> faces = new HashMap<>(6);
    /** the colour of the dice (white or black), encoded as either 'w' or 'b' */
    private char color;

    /** Constructor for creating a die of a certain colour initialised to
     * the state it has at the beginning of the game */
    public Die(char color) {}

    /** Constructor for just creating a die */
    public Die(int top, int left, int right, int bottom, int front, int back, char color) {}

    /** Method for permuting the dice's faces after a tip
     * (may be renamed to permute()) */
    public void tip(char direction) {}
}
