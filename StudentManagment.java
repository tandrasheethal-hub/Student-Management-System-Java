package Project;
import java.util.*;

public class StudentManagment {
	static ArrayList<Student> students=new ArrayList<>();
	static Scanner sc=new Scanner(System.in);
	
	static void insertStudent() {
        System.out.println("Enter Student ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student NAME:");
        String name = sc.nextLine();
        System.out.println("Enter Student AGE:");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student COURSE:");
        String Course = sc.nextLine();
        students.add(new Student(id,name,age,Course));
        System.out.println("STUDENT INSERTED SUCCESSFULLY");
	}
	static void displayStudents() {
		if(students.isEmpty()) {
			System.out.println("No Students Found");
		}
		else {
			for(Student s: students) {
				s.display();
				
			}
		}
	}
	static void updateStudent() {
		System.out.println("Enter student id to Update:");
		int id=sc.nextInt();
		sc.nextLine();
		for(Student s: students) {
			if(s.id==id) {
				System.out.println("Enter new name:");
				s.name=sc.nextLine();
				System.out.println("Enter new Age:");
				s.age=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter new Course:");
				s.Course=sc.nextLine();
				
				System.out.println("Student updated successfully");
				return;
			}
		}
		System.out.println("Student not found");
	}
	static void deleteStudent() {
		System.out.println("Enter student id to delete: ");
		int id=sc.nextInt();
		for(Student s: students) 
		{
				if(s.id==id) 
				{
					students.remove(s);
					System.out.println("Student deleted successfully");
					return;
		        }
		}
		System.out.println("Student not found");
	}
	static void searchNames() {
		CursorDemo.displayNames(students);
	}
	public static void main(String[] args) {
		while(true) {
			System.out.println("1.Insert Student: ");
			System.out.println("2.Display Student: ");
			System.out.println("3.Update Student: ");
			System.out.println("4.Delete Student: ");
			System.out.println("5.Exit: ");
			System.out.println("Enter Your Choice:");
			int choice=sc.nextInt();
			switch (choice) {
			case 1:
				insertStudent();
				break;
			case 2:
				displayStudents();
				break;
			case 3:
				updateStudent();
				break;
			case 4:
				deleteStudent();
				break;
			case 5:
				searchNames();
				break;
			case 6:
				System.out.println("Thank You");
				System.exit(0);
				default:
					System.out.println("Invalid choice");
			}
		}
		
	}

}
