import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.println("Input integers for:");
        
        System.out.print("a: ");
        double a = in.nextDouble();
        System.out.print("b: ");
        double b = in.nextDouble();
        System.out.print("c: ");
        double c = in.nextDouble();
        
        if (a % 1 != 0 || b % 1 != 0 || c % 1 != 0) {
            System.out.println("NEED TO INPUT INTEGER!");
            return;
        }
        
        if (a == 0 || b == 0 || c == 0) {
            System.out.println("Error: length cannot be zero");
        } else if (a < 0 || b < 0 || c < 0) {
            System.out.println("Error: length cannot be negative");
        } else if (a+b > c && b+c > a && a+c > b ){
            System.out.println("You can form a triangle!");
        } else {
            System.out.println("You cannot form a triangle!");
        }
    }
}