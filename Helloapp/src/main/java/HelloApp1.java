public class HelloApp1 {
import java.util.Scanner;

    public class VotingEligibility {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int[] ages = new int[10];

            // Taking input
            System.out.println("Enter ages of 10 students:");
            for (int i = 0; i < ages.length; i++) {
                ages[i] = sc.nextInt();
            }

            // Checking eligibility
            for (int i = 0; i < ages.length; i++) {
                if (ages[i] < 0) {
                    System.out.println("Invalid age");
                } else if (ages[i] >= 18) {
                    System.out.println("The student with the age " + ages[i] + " can vote.");
                } else {
                    System.out.println("The student with the age " + ages[i] + " cannot vote.");
                }
            }

            sc.close();
        }
    }
}

