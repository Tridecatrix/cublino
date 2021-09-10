package comp1140.ass2;

import java.util.ArrayList;

public class Cublino {

    /**
     * Task 3:
     * Determine whether the input state is well formed or not.
     * Note: you don't have to consider whether the state is valid for this task.
     * A state is well formed if it has the following format:
     * [variant][dice]*
     * where [variant] and [dice] are replaced by the corresponding substrings below. Note that [dice]* means zero or
     * more repetitions of the [dice] substring.
     *
     * 1. [variant] The variant substring is a single character which is either an upper or lower case 'p' or 'c' - The
     * letter encodes which variant the of the rules the game is using and the case represents the turn of the current
     * player.
     *
     * 2. [dice] The dice substring contains three characters. The first character can be either an upper or lower case
     * letter in the range 'a' to 'x'. The letter encodes the orientation of the dice and the case encodes which player
     * the dice belongs two. The next two characters encode the position of the dice in the format [column][row] where
     * the column is one character in the range 'a' to 'g' and the row is one character in the range '1' to '7'.
     *
     * See the "Encoding Game State" section in the README for more details.
     *
     * @param state a string representing a game state
     * @return true if the input state is well formed, otherwise false
     */
    public static Boolean isStateWellFormed(String state) {
        if (state == null || (state.length() - 1) % 3 != 0) return false;


        // check that first character is a valid variant type
        if (Character.toLowerCase(state.charAt(0)) != 'c'
                && Character.toLowerCase(state.charAt(0)) != 'p') return false;

        // otherwise, go through the string, blocks of 3 at a time
        for (int i = 1; i < state.length(); i += 3) {
            if (((int) Character.toLowerCase(state.charAt(i))) < 97
                    || ((int) Character.toLowerCase(state.charAt(i))) > 120) return false;
            else if (((int) state.charAt(i+1)) < 97 || ((int) state.charAt(i+1)) > 103) return false;
            else if (!Character.isDigit(state.charAt(i+2))
                    || (Character.digit(state.charAt(i+2), 10) > 7)
                    || (Character.digit(state.charAt(i+2), 10) < 1)) return false;
        }

        return true;
    }

    /**
     * Task 4:
     * Determine whether the input state is valid.
     * A game state is valid if it satisfies the conditions below. Note that there are some shared conditions and
     * some conditions which are specific to each variant of the game. For this task you are expected to check states
     * from both variants.
     *
     * [Both Variants]
     * 1. The game state is well formed.
     * 2. No two dice occupy the same position on the board.
     *
     * [Pur]
     * 1. Each player has exactly seven dice.
     * 2. Both players do not have all seven of their dice on the opponent's end of the board (as the game would have
     * already finished before this)
     *
     * [Contra]
     * 1. Each player has no more than seven dice.
     * 2. No more than one player has a dice on the opponent's end of the board.
     *
     * @param state a string representing a game state
     * @return true if the input state is valid, otherwise false
     */
    public static Boolean isStateValid(String state) {
        if (!isStateWellFormed(state)) return false;

        // extract the dice from the state string
        ArrayList<String> p1Dice = new ArrayList<>();
        ArrayList<String> p2Dice = new ArrayList<>();
        ArrayList<String> dice = new ArrayList<>();
        for (int i = 1; i < state.length(); i += 3) {
            dice.add(state.substring(i, i+3));

            if (Character.isUpperCase(state.charAt(i))) p1Dice.add(state.substring(i, i+3));
            else p2Dice.add(state.substring(i, i+3));
        }

        char variant = Character.toLowerCase(state.charAt(0));

        // check that dice all occupy distinct positions
        if (dice.stream().map(d -> d.substring(1,3).toLowerCase()).distinct().count() != dice.size()) return false;

        if (variant == 'p') {
            // check that each player has 7 dice
            if (p1Dice.size() != 7 || p2Dice.size() != 7) return false;

            // check that for each player, not all of the dice are at
            // the end of the board (row = 7 for player 1, row = 1 for player 2)
            return !(p1Dice.stream().allMatch(d -> d.charAt(2) == '7') && p2Dice.stream().allMatch(d -> d.charAt(2) == '1'));
        }
        else if (variant == 'c') {
            // check that each player has at most 7 dice
            if (p1Dice.size() > 7 || p2Dice.size() > 7) return false;

            // check that no more than one player has gotten a dice to the end of the board
            // (one of the players must have no dice at the end)
            // plus that there's at least one die remaining (since the rules don't
            // allow for all the die in a battle to all be removed, so some die must
            // remain at the end)
            return dice.size() != 0 &&
                    (p1Dice.stream().noneMatch(d -> d.charAt(2) == '7')
                    || p2Dice.stream().noneMatch(d -> d.charAt(2) == '1'));
        }

        // one of the above cases must happen, and a return statement is reached
        // in either case, but java doesn't know that
        return true;
    }

    /**
     * Task 6:
     * Determine whether a state represents a finished Pur game, and if so who the winner is.
     *
     * A game of Cublino Pur is finished once one player has reached the opponent's end of the board with all seven of
     * their dice. Each player then adds the numbers facing upwards on their dice which have reached the opponent's end
     * of the board. The player with the highest total wins.
     *
     * You may assume that all states input into this method will be of the Pur variant and that the state will be
     * valid.
     *
     * @param state a Pur game state
     * @return 1 if player one has won, 2 if player two has won, 3 if the result is a draw, otherwise 0.
     */
    public static int isGameOverPur(String state) {
        // edited version of code from task 3 that now counts number of dice at end of board and sums their values
        int whiteendcount = 0;
        int blackendcount = 0;
        int whiteendscore= 0;
        int blackendscore = 0;
        for (int i = 1; i < state.length(); i += 3) {
            if (Character.isUpperCase(state.charAt(i))){
                if(state.charAt(i+2) == '7'){
                    whiteendcount +=1;
                    int top =  state.charAt(i) - 'A';
                    whiteendscore += 1+ top/4;
                }
            }
            else {
                if(state.charAt(i+2) == '1'){
                    blackendcount +=1;
                    int top =  state.charAt(i) - 'a';
                    blackendscore += 1+ top/4;
                }
            }
        }
        // checks if either player has 7 dice at the end
        if(blackendcount == 7 || whiteendcount == 7){
            // returns outcome based on players scores
            if(whiteendscore==blackendscore) {
                return 3;
            }

            if(whiteendscore >blackendscore){
                return 1;
            }

            else {
                return 2;
            }
        }
        else return 0;
    }

    /**
     * Task 7:
     * Determine whether a single step of a move is valid for a given Pur game.
     * A step is encoded as follows: [position][position]. The [position] substring is a two character string encoding a
     * position on the board. The first position represents the starting position of the dice making the step and the
     * second position represents the ending position of the dice making the step. You may assume that the step strings
     * input into this method are well formed according to the above specification.
     *
     * A step is valid if it satisfies the following conditions:
     * 1. It represents either a tilt or a jump of a dice.
     * 2. The ending position of the step is not occupied.
     * 3. The step moves towards the opponent's end of the board or horizontally (along its current row).
     * 3. If it is a jump step, there is a dice in the position which is jumped over.
     *
     * You may assume that all states input into this method will be of the Pur variant and that the state will be
     * valid.
     *
     * @param state a Pur game state
     * @param step a string representing a single step of a move
     * @return true if the step is valid for the given state, otherwise false
     */
    public static Boolean isValidStepPur(String state, String step) {
        String startpos = step.substring(0,2);
        String endpos = step.substring(2,4);
        int playermulti;

        if (Character.isUpperCase(state.charAt(0))) playermulti = 1;
        else playermulti = -1;

        int moveforwards = playermulti*(endpos.charAt(1) - startpos.charAt(1));
        int movesideways = endpos.charAt(0) - startpos.charAt(0);

        // deals with backwards moves and moves too large
        if(moveforwards<0) return false;
        if(moveforwards!=0 && movesideways!=0) return false;
        if(moveforwards>2 || movesideways >2 || movesideways <-2)return false;

        // sets up to check if a jump move has a middle die
        boolean middleposthere = true;
        String midpos = "";

        if(moveforwards == 2 || movesideways ==2 || movesideways == -2){
            middleposthere = false;
            int colmid =  (endpos.charAt(0) + startpos.charAt(0))/2;
            int rowmid =  (endpos.charAt(1) + startpos.charAt(1))/2;
            midpos = Character.toString(colmid) + Character.toString(rowmid);
        }

        // checks if there is a dice already in final position and if there is the dice needed for a jump
        for (int i = 1; i < state.length(); i += 3) {
            if(endpos.equals(state.substring(i+1, i+3))){
                return false;
            }
            if(!middleposthere && midpos.equals(state.substring(i+1, i+3))) middleposthere = true;
        }
        // will always be true if it is a tip move
        return middleposthere;
    }

    /**
     * Task 8:
     * Determine whether a move (sequence of steps) is valid for a given game.
     * A move is encoded as follows [position]*. The [position] substring encodes a position on the board. This encoding
     * lists a sequence of positions that a dice will have as it makes a move. Note that [position]* means zero or more
     * repetitions of the [position] substring. You may assume that the move strings input into this method are well
     * formed according to the above specification.
     *
     * A move is valid if it satisfies the following conditions:
     * 1. The starting position of the move contains a dice belonging to the player who's turn it is.
     * 2. All steps in the move are valid.
     * 3. The move contains at least one step.
     * 4. Only the first step may be a tipping step.
     * 5. The starting and ending positions of the moved dice are different.
     *
     * You may assume that all states input into this method will be of the Pur variant and that the state will be
     * valid.
     *
     * @param state a Pur game state
     * @param move a string representing a move
     * @return true if the move is valid for the given state, otherwise false
     */
    public static Boolean isValidMovePur(String state, String move) {
        if(move.length()<4 || move.length()%2 != 0){return false;}
        if(move.substring(0,2).equals(move.substring(move.length()-2))){return false;}
        for(int i = 0;i<move.length()-2;i=i+2){
            if(!isValidStepPur(state,move.substring(i,i+4))){return false;}
            if(i!=0){
                if(move.charAt(i+3) - move.charAt(i+1) != 2 && Math.abs(move.charAt(i+2) - move.charAt(i)  )!=2){ return false;}
            }
        }
        boolean correctdiceinposition = false;
        boolean isplayer1turn = Character.isUpperCase(state.charAt(0));
        for(int i = 1;i<state.length()-2;i=i+3){
            if(move.substring(0,2).equals(state.substring(i+1,i+3))){
                if(isplayer1turn == Character.isUpperCase(state.charAt(i))){correctdiceinposition =true;}
            }

        }
        return correctdiceinposition;
    }

    /**
     * Task 9:
     * Given a Pur game state and a move to play, determine the state that results from that move being played.
     * If the move ends the game, the turn should be the player who would have played next had the game not ended. If
     * the move is invalid the game state should remain unchanged.
     *
     * You may assume that all states input into this method will be of the Pur variant and that the state will be
     * valid.
     *
     * @param state a Pur game state
     * @param move a move being played
     * @return the resulting state after the move has been applied
     */
    public static String applyMovePur(String state, String move) {
        return null; // FIXME Task 9 (P)
    }

    /**
     * Task 11:
     * Given a valid Pur game state, return a valid move.
     * This task imposes an additional constraint that moves returned must not revisit positions previously occupied as
     * part of the move (ie. a move may not contain a jumping move followed by another jumping move back to the previous
     * position).
     *
     * You may assume that all states input into this method will be of the Pur variant and that the state will be
     * valid.
     *
     * @param state a Pur game state
     * @return a valid move for the current game state.
     */
    public static String generateMovePur(String state) {
        return null; // FIXME Task 11 (D)
        // FIXME Task 13 (HD): Implement a "smart" generateMove()
    }

    /**
     * Task 14a:
     * Determine whether a state represents a finished Contra game, and if so who the winner is.
     *
     * A player wins a game of Cublino Contra by reaching the opponent's end of the board with one of their dice.
     *
     * You may assume that all states input into this method will be of the Contra variant and that the state will be
     * valid.
     *
     * @param state a Contra game state
     * @return 1 if player one has won, 2 if player two has won, otherwise 0.
     */
    public static int isGameOverContra(String state) {
        return -1; // FIXME Task 14a (HD)
    }

    /**
     * Task 14b:
     * Given a Contra game state and a move to play, determine the state that results from that move being played.
     * If the move ends the game, the turn should be the player who would have played next had the game not ended. If
     * the move is invalid the game state should remain unchanged. See the README for what constitutes a valid Contra
     * move and the rules for updating the game state.
     *
     * You may assume that all states input into this method will be of the Contra variant and that the state will be
     * valid.
     *
     * @param state a Contra game state
     * @param move a move being played
     * @return the resulting state after the move has been applied
     */
    public static String applyMoveContra(String state, String move) {
        return null; // FIXME Task 14b (HD)
    }

    /**
     * Task 14c:
     * Given a valid Contra game state, return a valid move.
     *
     * You may assume that all states input into this method will be of the Contra variant and that the state will be
     * valid.
     *
     * @param state the Pur game state
     * @return a move for the current game state.
     */
    public static String generateMoveContra(String state) {
        return null; // FIXME Task 14c (HD)
    }

}
