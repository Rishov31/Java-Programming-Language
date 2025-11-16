import java.util.*;
public class Clgday2 {
    static class Grader {
        private int score;

        // Constructor
        public Grader(int score) {
            this.score = score;
        }

        // Method to calculate and return letter grade
        public String letterGrade() {
            if (score >= 90 && score <= 100) {
                return "O";
            } else if (score >= 80 && score < 90) {
                return "E";
            } else if (score >= 70 && score < 80) {
                return "A";
            } else if (score >= 60 && score < 70) {
                return "B";
            } else if (score >= 50 && score < 60) {
                return "C";
            } else {
                return "F";
            }
        }
    }

    public class GraderDemo {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Read score from the user
            System.out.print("Enter the score: ");
            int score = scanner.nextInt();

            // Validate score
            if (score < 0 || score > 100) {
                System.out.println("Invalid score. Score must be between 0 and 100.");
            } else {
                // Create Grader object
                Grader grader = new Grader(score);

                // Get and print the grade
                System.out.println("Grade: " + grader.letterGrade());
            }

            scanner.close();
        }
    }
}
