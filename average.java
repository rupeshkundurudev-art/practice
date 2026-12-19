class average {
	public static void main() {
		int sum = 0;
		int[] marks = {45,65,65,45,67,89,78};
		for(int i = 0;i<=marks.length -1;i++) {
			sum = sum + marks[i];
		}
		double average = sum/marks.length;
		System.out.print(average);
	}
}