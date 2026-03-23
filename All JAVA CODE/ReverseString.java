import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        String a=sc.next();
        int b=a.length();
        for(int i=0 ; i<b ; i++){
            System.out.print(a.charAt(b-i-1));
        }
            
    }
    
}
