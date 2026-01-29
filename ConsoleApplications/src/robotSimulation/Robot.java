package robotSimulation;

import java.util.Random;

public class Robot {
	private static int robotCount = 0;
	private int x; 
	private int y;
	private int id;
	private Direction direction;
	
	// Other parts of the Robot class...

    /**
     * Is the Robot at this x,y position
     * @param sx    x position
     * @param sy    y position
     * @return      true if Robot is at sx,sy, false otherwise
     */
	
	public enum Direction {
        NORTH, EAST, SOUTH, WEST;

        private static final Direction[] VALUES = values();
        private static final int SIZE = VALUES.length;
        private static final Random RANDOM = new Random();
        

        public static Direction getRandomDirection() {
            return VALUES[RANDOM.nextInt(SIZE)];
        }

        public Direction nextDirection() {
            return VALUES[(this.ordinal() + 1) % SIZE];
        }
    }
	
	 public void displayRobot(ConsoleCanvas c) {
	        c.showIt(x, y, 'D');  // Assuming x and y are the coordinates of the Robot
	    }
	

	public boolean isHere(int sx, int sy) {
        return (this.x == sx && this.y == sy);  // Check if the robot is at the given position
    }
	
	public void tryToMove(RobotArena arena) {
		int newX = x;
		int newY = y;
		
		switch (direction) {
		case NORTH :
			newY--;
			break;
        case EAST:
            newX++;
            break;
        case SOUTH:
            newY++;
            break;
        case WEST:
            newX--;
            break;
		}
		
		if (arena.canMoveHere(newX, newY)) {
            // Move to the new position
            x = newX;
            y = newY;
        } else {
            // Change direction if unable to move
            direction = direction.nextDirection();
        }
	}
	
	
	public Robot(int x, int y) {
		this.x = x;
		this.y = y;
		this.id = robotCount++;
	}
	 
	public Robot(int x, int y, Direction direction) {
	        this.x = x;
	        this.y = y;
	        this.direction = direction;
	    }
	
	public String toString() {
		return "Robot " + id + " is at " +  x + ", " + y;
	}

	public static void main(String[] args) {
		Robot robot1 = new Robot (5, 3); 
		System.out.println(robot1.toString());

	}


	public String toStringForFile() {
		// TODO Auto-generated method stub
		return x + " " + y + " " + direction.name();
	}

}
