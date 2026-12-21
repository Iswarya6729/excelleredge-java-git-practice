import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter radius: ");
            double radius = input.nextDouble();

            double result = Math.PI * radius * radius;
            System.out.println("Result = " + result);
        }
    }
}
