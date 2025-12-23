/*Ashton Chavez
 * Project 2
 * February 6, 2024
 * 
 * Class representing an undergraduate student, 
 * extending the basic Student class.
 */
public class Undergraduate extends Student {
    private String year;

    // Constructor
    public Undergraduate(String name, int creditHours, int qualityPoints, String year) {
        super(name, creditHours, qualityPoints);
        this.year = year;
    }

    // Check eligibility for honor society for undergraduates
    @Override
    public boolean eligibleForHonorSociety() {
        // Additional requirement for juniors and seniors
        return super.eligibleForHonorSociety() && (year.equals("Junior") || year.equals("Senior"));
    }

    // Represent undergraduate as a string
    @Override
    public String toString() {
        return super.toString() + ", Year: " + year;
    }
}