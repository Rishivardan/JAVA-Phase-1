import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = input.next();

        //Input Age with validation
        System.out.println("Enter your age: ");
        int age = input.nextInt();

        if (age<0 || age>100){
            System.out.println("Age is Invalid");
            return;
        }

        //favourite number
        System.out.println("How many favourite number do you want to enter? ");
        int n = input.nextInt();
        int[] favourite_number = new int[n];

        for(int i=0; i<n; i++){
            System.out.println("Enter the favourite number"+(i+1)+":");
            favourite_number[i]=input.nextInt();
        }

        //display the information
        System.out.println("\n---User Details---");
        System.out.printf("%-15s %-15s %-20s%n","Name","Age","Favourite Numbers");
        System.out.println("---------------------------------------------------------");

        //join favourite numbers into a string
        String favNums="";
        for(int i=0; i<n; i++){
            favNums += favourite_number[i]+" ";
        }
        System.out.printf("%-15s %-15d %-20s%n", name, age, favNums);
    }
}