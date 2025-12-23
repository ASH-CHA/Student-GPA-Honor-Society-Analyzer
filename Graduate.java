/*Ashton Chavez
 * Project 2
 * February 6, 2024
 * 
 * Class representing a graduate student, extending the basic Student class.
 */
public class Graduate extends Student {
    private String degreeSought;

    // Constructor
    public Graduate(String name, int creditHours, int qualityPoints, String degreeSought) {
        super(name, creditHours, qualityPoints);
        this.degreeSought = degreeSought;
    }

    // Check eligibility for honor society for graduates
    @Override
    public boolean eligibleForHonorSociety() {
        // Additional requirement for master's degree
        return super.eligibleForHonorSociety() && degreeSought.equals("Masters");
    }

    // Represent graduate as a string
    @Override
    public String toString() {
        return super.toString() + ", Degree Sought: " + degreeSought;
    }
}