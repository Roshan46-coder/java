import java.util.*;
public class factorial {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        System.out.println("enter the number: ");
        int a = num.nextInt();
        int fact = 1;
        for(int i=1;i<=a;i++){
            fact*=i;
        }
        System.out.println("The factorial of "+a+" is :"+fact);
        
        
    }
}