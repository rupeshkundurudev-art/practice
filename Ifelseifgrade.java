public class Ifelseifgrade {
	public static void main () {
		int marks = 40;
		if(marks >= 80 ) {
			System.out.print("Grade A");
		} else if(marks >= 70 && marks <= 80) {
			System.out.print("Grade B"); 
		} else if(marks >= 50 && marks <= 69) {
			System.out.print("Grade C");
		} else {
			System.out.print("Need to Improve");
		}
	}
}