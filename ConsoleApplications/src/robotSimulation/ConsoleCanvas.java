package robotSimulation;

public class ConsoleCanvas {
	private char[][] canvas;
	private String studentNumber;
	
	public ConsoleCanvas(String sn) {
	    this.canvas = new char[6][19];  // Creating a 6x19 canvas
	    this.studentNumber = sn;

	    // Filling the canvas with '*' around the edges and spaces in the middle
	    for (int i = 0; i < 6; i++) {
	        for (int j = 0; j < 19; j++) {
	            if (i == 0 || i == 5 || j == 0 || j == 18) {
	                canvas[i][j] = '*';
	            } else {
	                canvas[i][j] = ' ';
	            }
	        }
	    }

	    // Placing the student ID in the top middle
	    int middle = (19 - studentNumber.length()) / 2;
	    for (int i = 0; i < studentNumber.length(); i++) {
	        if (middle + i >= 0 && middle + i < 19) {
	            canvas[0][middle + i] = studentNumber.charAt(i);
	        }
	    }
	}
	
	public void showIt(int x, int y, char symbol) {
		if (x >= 1 && x < canvas[0].length - 1 && y >= 1 && y < canvas.length - 1) {
			canvas[y][x] = symbol;
		}
	}
	
	public String toString() {
	    StringBuilder result = new StringBuilder();
	    for (char[] row : canvas) {
	        result.append(row).append('\n');
	    }
	    return result.toString();
	}


	public static void main(String[] args) {
		ConsoleCanvas c = new ConsoleCanvas("29814445");	// create a canvas
		c.showIt(4,3,'R');								// add a Robot at 4,3
		System.out.println(c.toString());				// display result
	}

}
