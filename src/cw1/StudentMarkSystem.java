package cw1;

public class StudentMarkSystem {

	public static void main(String[] args) {
		String[] students = {"Amit", "Priya", "Rahul", "Sneha", "Raj", "Pooja", "Vikas", "Neha", "Arjun", "Divya"};
		int[] marks = {45, 78, 62, 89, 34, 91, 55, 73, 88, 67};
		System.out.println("=== STUDENT MARK SYSTEM ===");
        System.out.println("---------------------------");
        for(int i = 0; i < students.length; i++) {
            System.out.println((i+1) + ". " + students[i] + " = " + marks[i]);
        }
        searchStudent(students, "Pooja");
        searchStudent(students, "Karan");
        searchStudent(students, "Amit");
        highestScorer(students, marks);
        countPassedStudents(students, marks);
		
	}
	static void searchStudent(String[] students, String name) {
	boolean found = false;
	int steps = 0;
	int i = 0;
	for(i=0; i < students.length; i++) {
		steps++;
		System.out.println("Checking: " + students[i]);
		if(students[i].equals(name)) {
			System.out.println("Found: " + name + " at index " + i + " | Steps = " + steps);
			found = true;
			break;
		}
	}
	if (i==0) {
		System.out.println("Best Case Scenario");
	}
	else if (i==9||i==10) {
		System.out.println("Worst Case Scenario");
	}
	if(!found) {
		System.out.println(name + " Not Found!" + " | Steps = " + steps);
		}
	}
	static void highestScorer(String[] students, int[] marks) {
		String topStudent = students[0];
		int highest = marks[0];
		for (int i = 1;i<students.length;i++) {
			if (highest<marks[i]) {
				highest = marks[i];
				topStudent = students[i];
			}
		}
		System.out.println("Top Student: "+topStudent+" = "+highest);
	}
	static void countPassedStudents(String[] students, int[] marks) {
		int count = 0;
		for (int i = 0;i<students.length;i++) {
			count += (marks[i]>=60)?1:0;
		}
		System.out.println("Students scoring above 60 = "+count);
	}
}
