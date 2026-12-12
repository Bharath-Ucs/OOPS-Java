import java.util.Scanner;

class Student {
    String usn;
    String name;

    // Method to accept student details
    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume the leftover newline character

        // Declare an array of Student references
        Student[] students = new Student[n];

        // Instantiate and accept details for each student
        for (int i = 0; i < n; i++) {
            students[i] = new Student();
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            students[i].acceptDetails(sc);
        }

        // Display details of all students
        System.out.println("\n--- Student Information ---");
        for (int i = 0; i < n; i++) {
            students[i].displayDetails();
        }

        sc.close();
        System.out.println("Bharath U\n1WN52CS051");
    }
}
