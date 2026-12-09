import java.util.Scanner;

/**
 * BMI Calculator
 * A simple console-based Java application that calculates Body Mass Index.
 *
 * BMI = weight in kilograms / (height in metres * height in metres)
 */
public class BMICalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       BMI CALCULATOR");
        System.out.println("================================");

        System.out.print("Enter your weight in kilograms: ");
        double weight = readPositiveNumber(scanner);

        System.out.print("Enter your height in centimetres: ");
        double heightCm = readPositiveNumber(scanner);

        double heightMetres = heightCm / 100.0;
        double bmi = weight / (heightMetres * heightMetres);

        System.out.printf("%nYour BMI is: %.2f%n", bmi);
        System.out.println("BMI Category: " + getCategory(bmi));

        scanner.close();
    }

    private static double readPositiveNumber(Scanner scanner) {
        while (true) {
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                if (value > 0) {
                    return value;
                }
                System.out.print("Please enter a number greater than zero: ");
            } else {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.next();
            }
        }
    }

    private static String getCategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25.0) {
            return "Normal weight";
        } else if (bmi < 30.0) {
            return "Overweight";
        } else {
            return "Obesity";
        }
    }
}
