class Sumarray {
	public static void main() {
		int sum = 0;
		int[] marks = {34,56,78,56,89,43};
		for(int mark : marks) {
			sum = sum + mark;
		}
		System.out.print(sum);
	}
}