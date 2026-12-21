import java.util.Scanner;

public class CylinderVolume {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter radius: ");
            double radius = input.nextDouble();
            System.out.print("Enter height: ");
            double height = input.nextDouble();

            double result = Math.PI * radius * radius * height;
            System.out.println("Result = " + result);
        }
    }
}
