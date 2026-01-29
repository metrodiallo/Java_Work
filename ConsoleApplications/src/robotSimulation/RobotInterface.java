package robotSimulation;

import java.util.Scanner;

public class RobotInterface {

	private Scanner s;							// scanner used for input from user
	private RobotArena myArena;				// arena in which Robots are shown
	    /**
	    	 * constructor for RobotInterface
	    	 * sets up scanner used for input and the arena
	    	 * then has main loop allowing user to enter commands
	     */
	    public RobotInterface() {
	    	 s = new Scanner(System.in);			// set up scanner for user input
	    	 myArena = new RobotArena(20, 10);
	    	 startInterface();   // create arena of size 20*6
	    }
	    public void startInterface() {
	        char ch;
	        do {
	        	displayMenu();
	        	System.out.print("Enter (A)dd Robot, get (I)nformation or e(X)it > ");
	        	ch = s.next().charAt(0);
	        	s.nextLine();
	        	
            switch (ch) {
                case 'A':
                case 'a':
                    myArena.addRobot();
                    break;
                case 'I':
                case 'i':
                    System.out.print(myArena.toString());
                    break;
                case 'D':
                case 'd':
                    doDisplay();
                    break;
                case 'X':
                case 'x':
                    break; // Exit the loop
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
                case 'N':
                case 'n':
                    createNewArena();
                    break;
                case 'S':
                case 's':
                    saveToFile();
                    break;
            }
        } while (ch != 'X' && ch != 'x');

        s.close();									// close scanner
	    }
	    
	    void doDisplay() {
	        // Determine the arena size
	        int arenaWidth = myArena.getArenaWidth();
	        int arenaHeight = myArena.getArenaHeight();

	        // Create a suitable sized ConsoleCanvas object
	        ConsoleCanvas canvas = new ConsoleCanvas("29814445");

	        // Call showRobots suitably
	        myArena.showRobots(canvas);

	        // Use the ConsoleCanvas.toString method
	        System.out.println(canvas.toString());
	    }
	    
	    private void displayMenu() {
	        System.out.println("Menu:");
	        System.out.println("A - Add Robot");
	        System.out.println("I - Information");
	        System.out.println("D - Display Arena");
	        System.out.println("N - New Arena");
	        System.out.println("S - Save to File");
	        System.out.println("L - Load from File");
	        System.out.println("X - Exit");
	        System.out.print("Enter your choice: ");
	    }
	    
		public static void main(String[] args) {
			new RobotInterface();	// just call the interface
		}
		
		void createNewArena() {
			System.out.print("Enter the width of the new arena: ");
		    int newWidth = s.nextInt();
		    
		    System.out.print("Enter the height of the new arena: ");
		    int newHeight = s.nextInt();
		    
		    myArena = new RobotArena(newWidth, newHeight);
		    System.out.println("New arena created successfully.");
		}
		
		void saveToFile() {
		    System.out.print("Enter the file name to save: ");
		    String fileName = s.next();
		    
		    try {
		        myArena.saveToFile(fileName); // Add this method in RobotArena class
		        System.out.println("Building saved to file successfully.");
		    } catch (Exception e) {
		        System.out.println("Error saving to file: " + e.getMessage());
		    }
		}
		void loadFromFile() {
		    System.out.print("Enter the file name to load: ");
		    String fileName = s.next();

		    try {
		        myArena.loadFromFile(fileName); // Add this method in RobotArena class
		        System.out.println("Building loaded from file successfully.");
		    } catch (Exception e) {
		        System.out.println("Error loading from file: " + e.getMessage());
		    }
		}
		
	}