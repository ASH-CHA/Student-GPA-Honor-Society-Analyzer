/*Ashton Chavez
 * Project 2
 * February 6, 2024
 * 
 * Class representing a basic student with name, 
 * credit hours, and quality points.
 */
// Student.java

public class Student {
    private String name;
    private int creditHours;
    private int qualityPoints;
    private static double gpaThreshold;

    // Constructor
    public Student(String name, int creditHours, int qualityPoints) {
        this.name = name;
        this.creditHours = creditHours;
        this.qualityPoints = qualityPoints;
    }

    // Calculate GPA
    public double gpa() {
        if (creditHours == 0) {
            return 0.0;
        }
        return (double) qualityPoints / creditHours;
    }

    // Check eligibility for honor society
    public boolean eligibleForHonorSociety() {
        return gpa() > gpaThreshold;
    }

    // Represent student as a string
    public String toString() {
        return "Name: " + name + ", GPA: " + gpa();
    }

    // Set GPA threshold
    public static void setGpaThreshold(double threshold) {
        gpaThreshold = threshold;
    }
}