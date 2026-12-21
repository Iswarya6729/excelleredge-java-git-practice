import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter celsius: ");
            double celsius = input.nextDouble();

            double result = celsius * 9.0 / 5.0 + 32;
            System.out.println("Result = " + result);
        }
    }
}
