import java.util.Scanner;

public class random{
    public static void main (String[]args){
        Scanner input = new Scanner(System.in);

        //generate number between 1-100

        int number = 1+ (int)(100* Math.random());


        //number of attempts
        int K = 5;
        boolean guessedCorrectly = false;

        System.out.println("A number is choosen between 1 and 100");
        System.out.println("You have unlimited attempts to guess number");

        //loops for K attempts
        while(!guessedCorrectly) {
            for (int i = 0; i < K; i++) {
                System.out.println("Enter your guess number");
                int guess = input.nextInt();

                if (guess == number) {
                    System.out.println("Congratulations your guess the correct number");
                    input.close();
                    return;
                }
                else if (guess < number) {
                    System.out.println("The number is greater than " + guess);

                }
                else {
                    System.out.println("The number is less than " + guess);
                }


            }

        }

        if(!guessedCorrectly){
            System.out.println("You have used maximum attempts");

            System.out.println("Do you want to continue (Yes/No)");
            String response = input.next();

            if(!response.equalsIgnoreCase("yes")){
                System.out.println("The game is over The correct number was "+ number);
                input.close();

            }
        }


    }
}