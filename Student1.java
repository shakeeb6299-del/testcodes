import java.util.ArrayList;
import java.util.Scanner;

class Student1 {
    private int studentID;
    private String name;
    private double marks;

    private static int totalStudents = 0;

    // Constructor
    public Student1(int id, String name, double marks) {
        this.studentID = id;
        this.name = name;
        this.marks = marks;
        totalStudents++;
    }

    // Display details
    public void displayDetails() {
        System.out.println("ID: " + studentID + ", Name: " + name + ", Marks: " + marks);
    }

    // Static method
    public static int getTotalStudents() {
        return totalStudents;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        var students = new ArrayList<Student1>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Input student details
        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter details for student " + i + ":");
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            // Add student to list
            students.add(new Student1(id, name, marks));
        }

        // Display all students
        System.out.println("\n---- Student Details ----");
        for (var s : students) {
            s.displayDetails();
        }

        // Print total
        System.out.println("Total number of students: " + Student1.getTotalStudents());
        
        sc.close();
    }
}
