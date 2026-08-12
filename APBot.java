import becker.robots.City;
import becker.robots.Direction;
import becker.robots.IPredicate;
import becker.robots.RobotSE;

public class APBot extends RobotSE {

	/**
	 * 
	 * @param arg0
	 * @param arg1
	 * @param arg2
	 * @param arg3
	 * @param nT
	 */
	public APBot(City arg0, int arg1, int arg2, Direction arg3, int nT) {
		super(arg0, arg1, arg2, arg3, nT);
		// TODO Auto-generated constructor stub
	}

	/**
	 * paints the interior area of a given polygon
	 */
	 public void paint() {

        fill();
    }

    /**
     * Recursive flood fill
     */
    private void fill() {

        // Base case: If the current square already contains a Thing, stop the recursion to avoid filling the same square again.
        if (canPickThing()) {
            return;
        }

        // Place a Thing on the current square to mark it as filled.
        putThing();

        // Check the square to the north.
        if (isNorthClear()) {

            moveNorth(); // Move into the northern square.

            fill(); // Recursively fill all connected squares from there.
 
            moveSouth(); // Return to the original position.
        }

        // Check the square to the south
        if (isSouthClear()) { 

            moveSouth();

            fill(); //Fills all the connected squares from there, by calling fill() again

            moveNorth(); //moves back to original tile
        }

        // Check the square to te east
        if (isEastClear()) {

            moveEast();

            fill(); //Fills all the connected squares by using recursion

            moveWest();
        }

        // Check the square to the west
        if (isWestClear()) {

            moveWest();

            fill(); //Fills all the connected squares from new tile, using recursion by calling fill() again.

            moveEast();
        }
    }

    /**
     * Checks whether there is a thing on the tile north of current pos
     */
    private boolean isNorthClear() {

        //moves to north tile
        faceNorth(); 
		move();

        //if you can't pick up a thing, then north is clear
		boolean northClear = !canPickThing();

        //moves back to original tile
		faceSouth();
		move();
        //returns whether there is a thing on the north tile or not
        return northClear;
    }

    /**
     * Checks whether there is a thing on the tile south of current pos
     */
    private boolean isSouthClear() {

        //moves to south tile
        faceSouth();
		move();

        //if there is not a thing on the tile, then south will be clear
		boolean southClear = !canPickThing();

        //moves back to original position
		faceNorth();
		move();

        //returns whether there is a thing on the south tile or not
		return southClear;

    }

    /**
     * Checks whether there is a thing on the tile north of current pos
     */
    private boolean isEastClear() {

        //moves to tile east of current pos
        faceEast();
		move();

        //if there is not a thing on the tile, then east will be clear
		boolean eastClear = !canPickThing();
        
        //returns to original pos
		faceWest();
		move();
		return eastClear;
    }

    /**
     * Checks whether there is a thing on the tile west of current pos
     */
    private boolean isWestClear() {

        //moves to tile east of current pos
        faceWest();
		move();

        //if there is not a thing on the tile, then west will be clear
		boolean westClear = !canPickThing();
		faceEast();
		move();
		return westClear;
		
    }

    //Moves to the North tile
    private void moveNorth() {

        faceNorth();
        move();
    }

    //Moves to the South Tile
    private void moveSouth() {

        faceSouth();
        move();
    }

    //Movesto the East Tile
    private void moveEast() {

        faceEast();
        move();
    }

    //Moves to the West Tile
    private void moveWest() {

        faceWest();
        move();
    }

    //Method for the Robot to face North
    private void faceNorth() {

        //Until the robot faces North, it is going to keep turning left
        while (!isFacingNorth()) {
            turnLeft();
        }
    }

    //Method for the robot to face South
    private void faceSouth() {

        //Robot will keep turning left, until it faces South
        while (!isFacingSouth()) {
            turnLeft();
        }
    }

    //Method for the Robot to face East
    private void faceEast() {

        //Until the robot faces east, it will keep turning left
        while (!isFacingEast()) {
            turnLeft();
        }
    }

    //Method for the robot to face west
    private void faceWest() {

        //Robot will keep turning left, until it faces west
        while (!isFacingWest()) {
            turnLeft();
        }
    }

}
