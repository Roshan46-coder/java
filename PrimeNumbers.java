import java.util.Scanner;

public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number (N) to display prime numbers up to: ");
        int N = scanner.nextInt();
        scanner.close();

        System.out.println("Prime numbers from 1 to " + N + " are:");
        
        for (int i = 2; i <= N; i++) {
            
            boolean isPrime = true;
            
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            
            if (isPrime) {
                System.out.print(i + " ");
            }
        }
    }
}