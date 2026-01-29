package robotSimulation;

public class robot {
	// Member variables
	int x,y,id;
	Direction direction;
	
	// Constructor
	public robot(int tempX,int tempY,int tempId, Direction tempDirection) {
		id = tempId;
		x = tempX;
		y = tempY;
		direction = tempDirection;
	}
	
	// Coordinates to string
	public String toString() {
		return String.format("Robot %d is at %d, %d\tDirection:%s", id,x,y,direction);
	}
	
	// Check if coordinates are used by other robots
	public boolean getRobotAt(int sx, int sy) {
		if (x == sx && y== sy) {
			return true;
		}
		return false;
	}
	
	// Add robot to ConsoleCanvas arena as `D`
	public void displayRobot(Consolecanvas c) {
		c.showIt(x, y, 'D');
	}
	
	// Move the robot in NESW sequence
    public void tryToMove(Robotarena arena) {
        int tempX = x;
        int tempY = y;

        // Calculate the next position
        switch (direction) {
            case NORTH:
            	tempY--;
                break;
            case EAST:
            	tempX++;
                break;
            case SOUTH:
            	tempY++;
                break;
            case WEST:
            	tempX--;
                break;
        }
        
        // Check new position by `canMoveHere` in RobotArena class
        if (arena.canMoveHere(tempX, tempY)) {
            x = tempX;
            y = tempY;
        } else {
            direction = direction.getNextDirection();
        }
    }
    
	
	// Main
	public static void main(String[] args) {
		// Make and display robots
		robot d = new robot(5,3,0,Direction.getRandomDirection());
		System.out.println(d.toString());
		
		// Display robot (ConsoleCanvas)
		Consolecanvas c = new Consolecanvas (20, 10, "29814445");
		d.displayRobot(c);
		System.out.println(c.toString());
		
		// Directions
		Robotarena myArena = new Robotarena(20, 10);
		d.tryToMove(myArena);
		System.out.println(d.direction);
	}
}
