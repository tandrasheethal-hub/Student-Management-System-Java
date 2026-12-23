package Project;

public class Student {
	
	int id;
	String name;
	int age;
	String Course;
	public Student(int id,String name,int age,String course) {
		this.id=id;
		this.name=name;
		this.age=age;
		this.Course=Course;
	}
	void display() {
		System.out.println("Id:"+id);
		System.out.println("Name: "+name);
		System.out.println("age:"+age);
		System.out.println("Course:"+Course);
		System.out.println("");
	}

}
