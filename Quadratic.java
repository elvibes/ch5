import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.println("Input integers for");
        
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
        
        if (a == 0) {
            System.out.println("No solution: cannot divide by zero");
        } else if (Math.pow(b, 2) - 4*a*c < 0) {
            System.out.println("No solution: negative number in square root");
        } else if ((Math.sqrt(Math.pow(b, 2) - 4*a*c) == 0)) {
            double x = (-1*b)/(2*a);
            System.out.println("One solution: x = " + x);
        } else {
            double x1 = (-1*b + Math.sqrt(Math.pow(b, 2) - 4*a*c))/(2*a);
            double x2 = (-1*b - Math.sqrt(Math.pow(b, 2) - 4*a*c))/(2*a);
            System.out.println("Two solutions: x = " + x1 + ", " + x2);
        }

    }
    
}