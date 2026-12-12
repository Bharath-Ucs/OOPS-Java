import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }
}

public class CollegePlacementSystem {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 5) {
            System.out.println("\n1.Register  2.Search  3.Remove  4.Display  5.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter USN: ");
                String usn = sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Branch: ");
                String branch = sc.nextLine();
                System.out.print("Enter CGPA: ");
                double cgpa = sc.nextDouble();
                sc.nextLine();

                Student s = new Student(usn, name, branch, cgpa);
                list.add(s);
                map.put(usn, s);
                System.out.println("Student Registered!");

            } else if (choice == 2) {
                System.out.print("Enter USN to search: ");
                String usn = sc.nextLine();
                Student s = map.get(usn);

                if (s != null) {
                    System.out.println("Found: " + s.usn + " | " + s.name + " | " + s.branch + " | " + s.cgpa);
                } else {
                    System.out.println("Student not found!");
                }

            } else if (choice == 3) {
                System.out.print("Enter USN to remove: ");
                String usn = sc.nextLine();
                Student s = map.remove(usn);

                if (s != null) {
                    list.remove(s);
                    System.out.println("Student removed!");
                } else {
                    System.out.println("Student not found!");
                }

            } else if (choice == 4) {
                Iterator<Student> it = list.iterator();
                while (it.hasNext()) {
                    Student s = it.next();
                    System.out.println(s.usn + " | " + s.name + " | " + s.branch + " | " + s.cgpa);
                }
            }
        }
        sc.close();System.out.println("Bharath U\n1WN52CS051");
    }
}
