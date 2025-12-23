/*Ashton Chavez
 * Project 2
 * February 6, 2024
 * 
 *  Main class for the project, reading student 
 * information from a file and displaying results.
 */
// Project2.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Project2 {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        double totalGpa = 0.0;

        try {
            Scanner scanner = new Scanner(new File("students.txt"));

            while (scanner.hasNextLine()) {
                String[] studentInfo = scanner.nextLine().split(" ");
                if (studentInfo.length > 4) {
                    String name = studentInfo[0] + " " + studentInfo[1];
                    String finalValue = studentInfo[4];
                    int creditHours = Integer.parseInt(studentInfo[2]);
                    int qualityPoints = Integer.parseInt(studentInfo[3]);

                    // Create an instance of Student with GPA thresholds
                    Student student;
                    if (finalValue.equals("Junior") || finalValue.equals("Senior")) {
                        student = new Undergraduate(name, creditHours, qualityPoints, finalValue);
                    } else {
                        student = new Graduate(name, creditHours, qualityPoints, finalValue);
                    }

                    // Add student to the list
                    students.add(student);

                    totalGpa += students.get(students.size() - 1).gpa();
                }
            }

            if (students.size() > 0) {
                double threshold = (totalGpa / students.size() + 4.0) / 2.0;
                Student.setGpaThreshold(threshold);

                System.out.println("GPA Threshold: " + threshold);

                System.out.println("Students Eligible for Honor Society:");
                for (Student student : students) {
                    if (student.eligibleForHonorSociety()) {
                        System.out.println(student);
                    }
                }
            } else {
                System.out.println("No student data available.");
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: students.txt not found.");
        }
    }
}