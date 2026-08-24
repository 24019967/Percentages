import java.util.Scanner;
public class Percentages2Java {

       public static void main(String[] args) {

   
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first double value: ");
            double num1 = input.nextDouble();
            
            System.out.print("Enter second double value: ");
            double num2 = input.nextDouble();
            
            computePercent(num1, num2);
            computePercent(num2, num1);
        }
    }

    public static void computePercent(double a, double b) {
        if (b == 0) {
            System.out.printf("%.2f cannot be expressed as a percentage of 0.00 (division by zero)%n", a);
            return;
        }
        double percent = (a / b) * 100;
        System.out.printf("%.2f is %.2f percent of %.2f%n", a, percent, b);
    }
}
