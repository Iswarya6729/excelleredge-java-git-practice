import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter principal: ");
            double principal = input.nextDouble();
            System.out.print("Enter rate: ");
            double rate = input.nextDouble();
            System.out.print("Enter time: ");
            double time = input.nextDouble();

            double result = principal * rate * time / 100.0;
            System.out.println("Result = " + result);
        }
    }
}
