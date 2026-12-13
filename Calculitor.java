package calculator;

import java.util.Scanner;


 //calculator (console app)
 

public class Calculitor {
    public static void main(String[] args) {
        // take value from user
        Scanner scan = new Scanner(System.in);
        double num1, num2;
        char c;
        System.out.print("Enter first number : ");
        num1 = scan.nextDouble();
        System.out.print("Enter second number : ");
        num2 = scan.nextDouble();
        System.out.print("Enter operator (+, -, *, /) : ");
        c = scan.next().charAt(0);
        System.out.println("Result : " + oper(num1, c, num2));

    }

    public static double oper(double num1, char c, double num2) {
double result = 0;

    try {
        switch(c) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("Division par zero impossible");
                    return 0;
                }
                result = num1 / num2;
                break;

            default:
                System.out.println("Operateur invalide");
                return 0;
        }

    } catch(Exception e) {
        System.out.println("Error : " + e.getMessage());
        return 0;
    }

    return result;

        
    }
}
    