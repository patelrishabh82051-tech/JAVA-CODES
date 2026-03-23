import java.util.Scanner;
import java.util.*;
public class CountVowelsUpperLower {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        String a=sc.next();
        int vov=0;
        int con=0;
        int b=a.length();
        for(int i=0 ; i<b ; i++){
            if(a.charAt(i)=='a' || a.charAt(i)=='e' || a.charAt(i)=='i'){
                vov++;
            }
        }
        System.out.println(vov);
        System.out.println(a.toLowerCase());
        System.out.println(a.toUpperCase());
        
        
    }
    
}
