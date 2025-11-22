import java.util.Scanner;

public class FibonacciNthTerm {
    static long fibonacci(long n) {
        if (n == 1) {
            return 0;
        } else if (n == 2) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        long n = sc.nextInt();
        long result = fibonacci(n);


        System.out.println("The " + n + "th Fibonacci term is: " + result);
    }
}
