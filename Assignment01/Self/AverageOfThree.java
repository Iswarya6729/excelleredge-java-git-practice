import java.util.Scanner;

public class AverageOfThree {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first: ");
            double first = input.nextDouble();
            System.out.print("Enter second: ");
            double second = input.nextDouble();
            System.out.print("Enter third: ");
            double third = input.nextDouble();

            double result = (first + second + third) / 3.0;
            System.out.println("Result = " + result);
        }
    }
}
