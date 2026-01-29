package robotSimulation;

import java.util.Random;
import java.util.ArrayList;

public class Robotarena {
	// Member variables
	int x,y;	
	Random randomGenerator;
	ArrayList<robot> robots;
	
	// Constructor
	public Robotarena(int tempX,int tempY) {
		x = tempX;
		y = tempY;
		randomGenerator = new Random();
		robots = new ArrayList<robot>();
	}
	
	// Adding new robots (robot ID will be determined based on the robot's place in the array)
	public robot addRobot() {
		int tempX = randomGenerator.nextInt(1,x-1), tempY = randomGenerator.nextInt(1,y-1);
		
		// Check for robots in the same space
		if (getRobotAt(tempX,tempY) != null) {
			while (getRobotAt(tempX,tempY) != null){
				tempX = randomGenerator.nextInt(1,x-1);
				tempY = randomGenerator.nextInt(1,y-1);
			}
		}
		
		// Create robot
		robot tempRobot = new robot(tempX,tempY,robots.size(),Direction.getRandomDirection());
		robots.add(tempRobot);
		return tempRobot;
	}
	
	// Adding new robots with fixed / known values (Good for file loading in RobotInterface)
	public robot addRobotFixed(int tempX,int tempY,int tempId,Direction tempDirection) {
		robot tempRobot = new robot(tempX,tempY,tempId,tempDirection);
		robots.add(tempRobot);
		return tempRobot;
	}
	
	// Size of arena and robot position
	public String toString() {
		String arenaSize = String.format("Arena size: %d x %d\n",x,y);
		String robotsData = "";
		for (robot r: robots) {
			robotsData = robotsData.concat(r.toString() + "\n");
		}
		return arenaSize + robotsData;
	}
	
	// See if x or y is used by another robot
	public robot getRobotAt(int tempX, int tempY) {
		for (robot r: robots) {
			if (r.x == tempX || r.y == tempY) {
				return r;
			}
		}
		return null;
	}

	// Add all robots to arena
	public void showRobots(Consolecanvas c) {
		for (robot r: robots) {
			r.displayRobot(c);
		}
	}

	// Display all robots in the arena
	void doDisplay() {
		Consolecanvas c = new Consolecanvas (x, y, "29814445");
		showRobots(c);
		System.out.println(c.toString());
	}
	
	// Validate robot `tryToMove` from Robot class
	public boolean canMoveHere(int tempX, int tempY) {
        int width = x;
        int height = y;

        // Check for borders and robots
        if (tempX < 1 || tempX >= width-1 || tempY < 1 || tempY >= height-1 || getRobotAt(tempX,tempY) == null) {
            return false;
        }
        return true; 
    }

	// Try to move all robots
	public void moveAllRobots() {
        for (robot r : robots) {
            r.tryToMove(this);
        }
    }

	// Main
	public static void main(String[] args) {
		// Setup and adding robots
		Robotarena a = new Robotarena(20,10);
		a.addRobot();
		a.addRobot();
		a.addRobot();
		System.out.println(a.toString());

		// Display all robots
		a.doDisplay();
	}
}
