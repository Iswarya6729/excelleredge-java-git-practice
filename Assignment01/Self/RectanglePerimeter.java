import java.util.Scanner;

public class RectanglePerimeter {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter length: ");
            double length = input.nextDouble();
            System.out.print("Enter width: ");
            double width = input.nextDouble();

            double result = 2 * (length + width);
            System.out.println("Result = " + result);
        }
    }
}
