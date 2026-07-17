import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Store marks of students
        ArrayList<Integer> grades = new ArrayList<>();

        // Input number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Input marks
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            int marks = sc.nextInt();
            grades.add(marks);
        }

        // Initialize variables
        int sum = 0;
        int highest = grades.get(0);
        int lowest = grades.get(0);

        // Calculate sum, highest and lowest
        for (int mark : grades) {
            sum += mark;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
            
        }

        // Calculate average
        double average = (double) sum / n;

        // Display report
        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.println("Total Students : " + n);
        System.out.println("Marks List     : " + grades);
        System.out.println("Average Marks  : " + average);
        System.out.println("Highest Marks  : " + highest);
        System.out.println("Lowest Marks   : " + lowest);
        System.out.println("====================================");

        sc.close();
    }
}