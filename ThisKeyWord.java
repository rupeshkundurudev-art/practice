class Student {
	String Name;
	void setName (String name) {
		this.Name = name;
	}
	void printName() {
		System.out.print("My name is " + Name);
	}
}
public class ThisKeyWord {
	public static void main () {
		Student std = new Student();
		std.setName("Rupesh");
		std.printName();		
	}
}