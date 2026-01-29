
package ForLabs;

import javax.swing.JOptionPane;

public class Week1Task2 {

	public static void main(String[] args) {
		String aString = JOptionPane.showInputDialog (null, "Enter a string");
		int countS = 0; // Initialize a variable to count the number of 's' characters
		for (int i = 0; i < aString.length(); i++) {
			if (aString.charAt(i) == 's' || aString.charAt(i) == 'S') {
				countS++;
			}
		}
		JOptionPane.showMessageDialog (null, "You entered " + aString +
		   				"\nThe number of s's in the string is: " + countS);
		// change to say The number of s's in the string is ...
	}

}
 