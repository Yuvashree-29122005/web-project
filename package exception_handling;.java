package exception_handling;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Demo {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int a = scan.nextInt();

            int b = 10 / 0;   // ArithmeticException
            System.out.println(b);
        }
        catch (InputMismatchException e) {
            System.out.println("InputMismatchException handled");
        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled");
        }

        System.out.println("Program ended");
        scan.close();
    }
}
