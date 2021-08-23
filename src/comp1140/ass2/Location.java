package comp1140.ass2;

// encoding locations (some methods implemented)
public class Location {
    private int x;
    private int y;

    /** default constructor; sets the location off board */
    public Location() {
        this.x = -1;
        this.y = -1;
    }

    /** constructor for creating a location with a given x and y value */
    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /** setter and getter methods */
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public int getX() { return this.x; }
    public int getY() { return this.y; }

    /** assuming board length and width 7x7, check if a location is on board */
    public boolean onBoard() { return (0 <= this.x && this.x < 7) || (0 <= this.y && this.y < 7); }

    // FOLLOWING METHODS NOT PROPERLY IMPLEMENTED

    /** given another location, checks if it's adjacent */
    public boolean isAdjacent(Location otherLoc) { return true; }

    /** generates array of locations adjacent to this location */
    public Location[] adjacentSpaces() { return new Location[] {}; }
}
