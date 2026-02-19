import java.util.Scanner;

public class EMICategory {
    public static void main(String[] args) {
        //Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter BMI value
        System.out.print("Enter BMI value: ");
        double bmi = scanner.nextDouble();
        
        // Determine health category based on BMI value
        if (bmi < 10.5) {
            System.out.println("Underweight");
        }else if (bmi >= 10.5 && bmi <= 24.9) {
            System.out.println("Normal");
        }else if (bmi >= 25 && bmi <= 29.9) {
            System.out.println("Overweight");
        }else {
            System.out.println("Obese");
        }
        // Close scanner
        scanner.close();
    }
}