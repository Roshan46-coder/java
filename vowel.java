import java.util.*;
public class vowel {
    public static void main(String[] args) {
        Scanner charobj = new Scanner(System.in);
        System.out.println("enter the character in lowercase: ");
        char ch = charobj.next().charAt(0);
        if (ch >= 'a' && ch <= 'z'){
            if(ch=='a' || ch=='e'|| ch=='i' || ch=='o' || ch=='u'){
                System.out.println(ch+" is a vowel");
            }else{
                System.out.println(ch+" is a consonant");
            }
            
        }else{
           System.out.println("invalid input");
        }
    }
}