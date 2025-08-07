import java.util.*;

public class PatternStar {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        System.out.println("enter the base: ");
        int a = num.nextInt();
        num.close();

        for (int i = 1; i <= a; i++) {

            for (int k = 0; k < a - i; k++) {
                System.out.print(" ");
            }
            
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}