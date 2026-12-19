class maximum {
	public static void main () {
		int[] marks = {34,56,22,67,89,56,43};
		int max = marks[0];
		for(int mark : marks) {
			if(mark > max) {
				max = mark;
			}
		}
		System.out.print(max);
	}
}