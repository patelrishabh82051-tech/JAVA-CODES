import java.util.*;
import java.util.Scanner;
public class ASCIIValueOfChars {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        String a=sc.nextLine();
       
        for(int i = 0; i < a.length(); i++){
            System.out.println(a.charAt(i) +" ==> "+ (int)a.charAt(i));
        }
            
        }

    
}
