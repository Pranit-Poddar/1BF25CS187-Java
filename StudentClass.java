
import java.util.Scanner;

class Student {
    String usn, name;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {
            s[i] = new Student();
            System.out.println("\nEnter details of Student " + (i + 1));
            s[i].accept(sc);
        }

        System.out.println("\nStudent Details:");

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            s[i].display();
        }

        sc.close();
    }
}
