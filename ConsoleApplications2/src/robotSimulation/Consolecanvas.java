package robotSimulation;

public class Consolecanvas {

	// Member variables
	int width;
	int height;
	String studentId;
	char[][] arena;
	
	// Constructor
	public Consolecanvas(int xT,int yT,String studentIdT){
		width = xT;
		height = yT;
		studentId = studentIdT;
		
        // Initialise the arena and add borders
		arena = new char[width][height];
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
            	// Set height
            	if (i == 0 || i == width-1) {
                    arena[i][j] = '#';
            	}
            	// Set width
            	if (j == 0 || j == height-1) {
            		arena[i][j] = '#';
            	}
            }
        }
        
        // Add student ID to top border
        int topMid = width / 2 - studentId.length() / 2;
        for (int i = 0; i < studentId.length(); i++) {
            arena[topMid + i][0] = studentId.charAt(i);
        }
	}
	
	// Add robot
	public void showIt(int x,int y,char letter) {
        if (x > 0 && x < arena.length - 1 && y > 0 && y < arena[0].length - 1) {
            arena[x][y] = 'R';
        }
	}
	
	// Print canvas (with robot)
	public String toString(){
		StringBuilder sb = new StringBuilder();
        for (int j = 0; j < arena[0].length; j++) {
            for (int i = 0; i < arena.length; i++) {
                sb.append(arena[i][j]);
            }
            sb.append('\n');
        }
        return sb.toString();
	}
	
	// Main
	public static void main(String[] args) {
		Consolecanvas c = new Consolecanvas (20, 10, "29814445");
		c.showIt(4,3,'R');
		System.out.println(c.toString());
	}
}