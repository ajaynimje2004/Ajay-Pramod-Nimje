package Problems;

import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number (a): ");
        double a = sc.nextDouble();

        System.out.print("Enter second number (b): ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (add / subtract / multiply / divide): ");
        String operation = sc.next();

        Calculator calc = new Calculator();
        double result = calc.calculate(a, b, operation);

        System.out.println("Result: " + result);

        sc.close();
    }
}

	
class Calculator {
    double calculate(double a, double b, String operation) {
        if (operation.equalsIgnoreCase("add")) {
            return a + b;
        } else if (operation.equalsIgnoreCase("subtract")) {
            return a - b;
        } else if (operation.equalsIgnoreCase("multiply")) {
            return a * b;
        } else if (operation.equalsIgnoreCase("divide")) {
            return a / b;
        } else {
            System.out.println("Invalid operation!");
            return 0;
        }
    }
}

