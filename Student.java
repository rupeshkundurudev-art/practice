class Student {
String name;
int age;
double percentage;
}
class StudentClassObject {
	public static void main () {
	  Student student = new Student();
	  student.name = "Rupesh";
		student.age = 14;
		student.percentage = 88.5;
	System.out.println(student.name);
	System.out.println(student.age);
	System.out.println(student.percentage);	
	}
}