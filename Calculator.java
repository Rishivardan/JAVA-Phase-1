import java.util.Scanner;

public class Calculator{
    public static void main(String[]args){
        Scanner input =new Scanner(System.in);

        System.out.println("-----Simple Calculator-----");
        System.out.println("1. Addition");
        System.out.println("2. Substraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.println("Enter the choice (1-4): ");
        int choice = input.nextInt();

        System.out.println("Enter the first number: ");
        double num1 = input.nextDouble();

        System.out.println("Enter the second number: ");
        double num2 = input.nextDouble();

        double result;

        switch (choice){
            case 1:
                result=num1+num2;
                System.out.println("Result: "+result);
                break;

            case 2:
                result=num1-num2;
                System.out.println("Result: "+result);
                break;

            case 3:
                result=num1*num2;
                System.out.println("Result: "+result);
                break;

            case 4:
                result=num1/num2;
                System.out.println("Result: "+result);
                break;

            default:
                System.out.println("Invalid choice please select from (1-4)");
        }


    }
}