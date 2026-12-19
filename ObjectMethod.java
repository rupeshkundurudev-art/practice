class Users {
	String Name;
	
	void displayName() {
		System.out.print("My name is " + Name);
	}
}
public class ObjectMethod {
	public static void main() {
		Users user = new Users();
		user.Name = "Rupesh";
		user.displayName();
	}
}