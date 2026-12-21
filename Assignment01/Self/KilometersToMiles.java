import java.util.Scanner;

public class KilometersToMiles {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter kilometers: ");
            double kilometers = input.nextDouble();

            double result = kilometers * 0.621371;
            System.out.println("Result = " + result);
        }
    }
}
