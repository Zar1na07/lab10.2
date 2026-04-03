import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StudetnFileReader {
    public static void main(String[] args) {
        int count = 0;

        try {
            Scanner sc = new Scanner(new File("students.txt"));
            System.out.println("Name  GPA Major");
            while (sc.hasNext()) {
                String firstName = sc.next();
                String lastName = sc.next();
                double gpa = sc.nextDouble();
                String major = sc.next();

                System.out.println(firstName + " " + lastName + " " + gpa + " " + major);
                count++;
            }

            sc.close();

            System.out.println("\nTotal students: " + count);

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}