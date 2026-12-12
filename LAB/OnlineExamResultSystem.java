import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    private String usn;
    private String name;
    private Integer marks; // Wrapper object for storing marks
    private Result status;

    public Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks; // Autoboxing: primitive int -> Integer object
        calculateResult();
    }

    private void calculateResult() {
        // Unboxing: Integer object -> primitive int for comparison
        int m = marks;

        if (m == -1) {
            status = Result.ABSENT;
        } else if (m >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    public void displayResult() {
        // Unboxing occurs when evaluating marks in arithmetic/conditional expressions
        int displayMarks = (marks == -1) ? 0 : marks;

        System.out.println("\n--- Examination Result ---");
        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);
        System.out.println("Marks Entered : " + marks + " (Effective Marks: " + displayMarks + ")");
        System.out.println("Result Status : " + status);
    }
}

public class OnlineExamResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 if Absent): ");
        int inputMarks = sc.nextInt();

        Student student = new Student(usn, name, inputMarks);
        student.displayResult();

        sc.close();
        System.out.println("Bharath U\n1WN52CS051");
    }
}
