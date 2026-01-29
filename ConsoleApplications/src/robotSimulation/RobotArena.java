package robotSimulation;

import java.util.Random;
import java.util.Scanner;

import robotSimulation.Robot.Direction;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;



public class RobotArena {
	private int width;
	private int height;
	private Random randomGenerator;
	private ArrayList<Robot> robots;
	
	public int getArenaWidth() {
	    return width();
	}

	private int width() {
		// TODO Auto-generated method stub
		return 0;
	}

	public int getArenaHeight() {
	    return height();
	}
	
	private int height() {
		// TODO Auto-generated method stub
		return 0;
	}

	public void showRobots(ConsoleCanvas c) {
        for (Robot robot : robots) 
            robot.displayRobot(c);
        }
	
	public Robot getRobotAt(int x, int y) {
        for (Robot robot : robots) {
            if (robot.isHere(x, y)) {
                return robot;  // Return the robot if found at the specified position
            }
        }
        return null;  // Return null if no robot is found at the specified position
    }
	
	public RobotArena (int width, int height) {
		this.width = width;
		this.height = height;
		this.robots = new ArrayList<>();
		this.randomGenerator = new Random();
}

	
	public void addRobot() {
		int randomX, randomY;

	    // Keep finding random positions until an empty position is found
	    do {
	        randomX = randomGenerator.nextInt(width);
	        randomY = randomGenerator.nextInt(height);
	    } while (getRobotAt(randomX, randomY) != null);  // Repeat if there is already a robot at the random position

	    Direction initialDirection = Direction.getRandomDirection();
        Robot newRobot = new Robot(randomX, randomY, initialDirection);
        robots.add(newRobot);
	}
	    
        public void saveToFile(String fileName) throws IOException {
            try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
                writer.println(width + " " + height);
                for (Robot robot : robots) {
                    writer.println(robot.toStringForFile());
                }
            }     
                
	}

	
	public String toString() {
		StringBuilder result = new StringBuilder();
		
		result.append("Arena ").append(width).append(" by ").append(height).append(" with Robots:\n");
		
		for (Robot robot : robots) {
			result.append(robot.toString()).append("\n");
		}
		
		return result.toString();
	}
	
	public static void main(String[] args) {
		RobotArena arena = new RobotArena(20, 10);
		arena.addRobot();
		arena.addRobot();
		arena.addRobot();
		
		System.out.println(arena.toString());
		

	}
	
	public boolean canMoveHere(int x, int y) {
		return x >= 0 && x < width && y >= 0 && y < height && getRobotAt(x, y) == null;
	}
	
	public void moveAllRobots() {
		for (Robot robot : robots) {
			robot.tryToMove(this);
		}
	}

	public void addRobotFromString(String robotInfo) {
	    Scanner scanner = new Scanner(robotInfo);
	    int x = scanner.nextInt();
	    int y = scanner.nextInt();
	    Direction direction = Direction.valueOf(scanner.next());

	    Robot newRobot = new Robot(x, y, direction);
	    robots.add(newRobot);
	    scanner.close();
	}
	
	public void loadFromFile(String fileName) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(fileName))) {
            int newWidth = scanner.nextInt();
            int newHeight = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character
            
            clearRobots();
            
            width = newWidth;  // Update the current instance's width
            height = newHeight;  // Update the current instance's height

            // Clear existing robots as we are loading a new configuration
            robots.clear();

            while (scanner.hasNextLine()) {
                String robotInfo = scanner.nextLine();
                addRobotFromString(robotInfo);
            }
        } 
	}
	private void clearRobots() {
        robots.clear();
    }
}
