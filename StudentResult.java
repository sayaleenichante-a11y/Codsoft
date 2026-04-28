import java.util.*;

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> names = new HashSet<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            sc.nextLine(); // buffer clear

            System.out.println("\n===== Student " + i + " =====");

            String name;

            // Duplicate name check loop
            while (true) {
                System.out.print("Enter Name: ");
                name = sc.nextLine();

                if (names.contains(name)) {
                    System.out.println("⚠ Student name already exists! Enter a different name.");
                } else {
                    names.add(name);
                    break;
                }
            }

            System.out.print("Enter marks in C Language: ");
            int c = sc.nextInt();

            System.out.print("Enter marks in C++: ");
            int c2 = sc.nextInt();

            System.out.print("Enter marks in Java: ");
            int j = sc.nextInt();

            System.out.print("Enter marks in Python: ");
            int p = sc.nextInt();

            int total = c + c2 + j + p;
            double percentage = total / 4.0;

            // Grade logic
            String grade;
            if (percentage >= 75)
                grade = "A";
            else if (percentage >= 60)
                grade = "B";
            else if (percentage >= 50)
                grade = "C";
            else
                grade = "Fail";

            // Weak subject logic
            int min = c;
            String weak = "C";

            if (c2 < min) {
                min = c2;
                weak = "C++";
            }
            if (j < min) {
                min = j;
                weak = "Java";
            }
            if (p < min) {
                min = p;
                weak = "Python";
            }

            // Output
            System.out.println("\n--- RESULT ---");
            System.out.println("Name: " + name);
            System.out.println("Total Marks: " + total);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);
            System.out.println("Weak Subject: " + weak + " (" + min + " marks)");

            // Percentage Bar
            System.out.print("Performance: ");
            int bars = (int) (percentage / 5);

            for (int k = 0; k < bars; k++) {
                System.out.print("█");
            }

            System.out.println();
        }

        sc.close();
    }
}