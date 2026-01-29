package robotSimulation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

import java.io.IOException;
import java.io.FileNotFoundException;


import java.util.Scanner;

public class Robotinterface {
    // Member variables
    private Scanner scanner;
    private Robotarena myArena;
    Consolecanvas canvas;

    // Constructor
    public Robotinterface() {
    	scanner = new Scanner(System.in);
        myArena = new Robotarena(20, 10);
        canvas = new Consolecanvas(myArena.x, myArena.y, "29814445");

        // Get input
        char ch = ' ';
        do {
        	// Get input
            System.out.print("(A)dd, (I)nformation, (D)isplay, (M)ove, (T)en loops, (N)ew arena, (S)ave, (L)oad or e(X)it > ");
            ch = scanner.next().charAt(0);
            scanner.nextLine();
            
            // Options
            switch (ch) {
            	// Add robot to arena
                case 'A':
                case 'a':
                    myArena.addRobot();
                    break;
                    
                // Display robots in arena
                case 'D':
                case 'd':
                    myArena.doDisplay();
                    break;
                    
                // Move all robots at once
                case 'M':
                case 'm':
                    myArena.moveAllRobots();
                    myArena.doDisplay();
                    System.out.print(myArena.toString());
                    break;
                    
                // Move all robots 10x
                case 't':
                case 'T':
                    for (int i = 0; i < 10; i++) {
                        myArena.moveAllRobots();
                        myArena.doDisplay();
                        System.out.print(myArena.toString());
                        try {
                            Thread.sleep(200);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                    
                // Save arena and robot information into file
                case 'S':
                case 's':
                    try {
                        // Get file name
                        Scanner fileScan = new Scanner(System.in);
                        System.out.print("Enter file name: ");
                        String filePath = fileScan.nextLine();
                        
                        // Open file
                        FileWriter fileWriter = new FileWriter(filePath);
                        BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

                        // Write info to the file
                        // Arena info -->	{x,y}
                        // Robot info -->	[x,y,id,direction]
                        bufferedWriter.write(String.format("{%d %d}", myArena.x, myArena.y));
                        bufferedWriter.newLine();
                        for (robot r : myArena.robots) {
                            bufferedWriter.write(String.format("[%s %d %d %s]", r.id, r.x, r.y, r.direction));
                            bufferedWriter.newLine();
                        }

                        bufferedWriter.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    break;
                    
                 // Load arena and robot info from file
                case 'L':
                case 'l':
                    try {
                    	// Get file name
	                	Scanner fileScan = new Scanner(System.in);
	                    System.out.print("Enter file name: ");
	                    String filePath = fileScan.nextLine();
	                    
	                    // Open file
                        FileReader fileReader = new FileReader(filePath);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);

                        // Read data from the file
                        String line;
                        while ((line = bufferedReader.readLine()) != null) {
                            line = line.trim();
                            
                            
                            // Create arena
                            if (line.startsWith("{") && line.endsWith("}")) {
                                line = line.substring(1, line.length() - 1);
                                String[] data = line.split("\\s+");
                                myArena = new Robotarena(Integer.valueOf(data[0]),Integer.valueOf(data[1]));
                            }
                            
                            // Create robots in the arena
                            // NOTE: this has to be edited if robot has more / less than 4 values
                            if (line.startsWith("[") && line.endsWith("]")) {
                                line = line.substring(1, line.length() - 1);
                                String[] data = line.split("\\s+");
                                System.out.print(data[0]);
                                myArena.addRobotFixed(Integer.parseInt(data[1]), Integer.parseInt(data[2]),Integer.parseInt(data[0]),Direction.valueOf(data[3]));
                            }
                        }
                                                
                        bufferedReader.close();
                    }
                    catch (FileNotFoundException e) {
                        System.err.println("File not found: " + e.getMessage());
                    }
                    catch (IOException e) {
                        e.printStackTrace();
                    }
                	
                	break;
                	
                // Make new arena
                case 'n':
                case 'N':
                    Scanner arenaScanner = new Scanner(System.in);

                    System.out.print("Arena X size: ");
                    int newX = arenaScanner.nextInt();
                    System.out.print("Arena Y size: ");
                    int newY = arenaScanner.nextInt();

                    // New arena
                    myArena = new Robotarena(newX, newY);
                    break;
                    
                // Show information about arena
                case 'I':
                case 'i':
                    System.out.print(myArena.toString());
                    break;
                    
                // Exit
                case 'x':
                    ch = 'X';
                    break;
            }
        } while (ch != 'X');

        scanner.close();
    }

    // Main
    public static void main(String[] args) {
        Robotinterface r = new Robotinterface();
    }
}
