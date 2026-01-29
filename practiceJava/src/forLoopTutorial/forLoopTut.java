package forLoopTutorial;

public class forLoopTut {

	public static void main(String[] args) {
		
		for(int i = 0; i < 3; i++ ) {
		System.out.println("I love dogs!");

		}
		for(int i = 0; i < 15; i++) {
			System.out.println(i);
		}
		int[] grades = {98, 100, 75, 83, 90};
		
		for(int i = 0; i < grades.length; i++ ) {
			System.out.println(grades[i]);
		}
	}
}