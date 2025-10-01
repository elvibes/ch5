import java.util.Random;
import java.util.Scanner;

public class GuessMyNumber {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(100) + 1;
        
        System.out.println("I'm thinking of a number between 1 and 100 (including both). Can you guess what it is?");
        System.out.print("Type a number: ");
        
        int n = in.nextInt();
        
        
        if (n > number) {
            System.out.println("Too high");
        } else if (n < number) {
            System.out.println("Too low");
        } else {
            System.out.println("You got it right! Congrats!");
            return;
        }
        
        System.out.print("Try again: ");
        n = in.nextInt();
        
        if (n > number) {
            System.out.println("Too high");
        } else if (n < number) {
            System.out.println("Too low");
        } else {
            System.out.println("You got it right! Congrats!");
            return;
        }
    
        System.out.print("Try again: ");
        n = in.nextInt();
        
        if (n > number) {
            System.out.println("Too high");
        } else if (n < number) {
            System.out.println("Too low");
        } else {
            System.out.println("You got it right! Congrats!");
            return;
        }
        
        System.out.println("The number I was thinking of is: " + number);
        System.out.println("You were off by: " + Math.abs(n-number));
    }
}