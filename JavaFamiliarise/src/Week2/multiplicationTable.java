package Week2;

/**
 * class to create a multiplication table
 * @author shsmchlr
*/
public class multiplicationTable {

	private int maxNum;				// up to maxNum*maxNum
	private int[][] TableData;			// 2D array to store these
	
	/**
	 * create table for 1*1 up to maxN*maxN
	 * @param maxN
	 */
	multiplicationTable(int maxN) {
	    maxNum = maxN;
	    TableData = new int[maxN][maxN];
	    makeTable();
	}

	private void makeTable() {
	    for (int i = 1; i <= maxNum; i++) {
	        for (int j = 1; j <= maxNum; j++) {
	            TableData[i - 1][j - 1] = i * j;
	        }
	    }
	}

	/**
	 * return string with the table
	 */
	public String toString() {
	    String res = "RJMs Multiplication Table" + "\n"; // Title for the string

	    // Add data from 2D array to res
	    for (int i = 1; i <= maxNum; i++) {
	        for (int j = 1; j <= maxNum; j++) {
	            res += i + " * " + j + " = " + TableData[i - 1][j - 1] + "\t"; // Use tabs for spacing
	        }
	        res += "\n"; // Move to the next line after completing a row
	    }

	    return res;
	}

	public static void main(String[] args) {
	    multiplicationTable mt = new multiplicationTable(10);
	    System.out.print(mt.toString());
		}
	}
