import java.util.Scanner;
import java.util.*;
public class CountOccurrenceOfChar{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        
        String a=sc.nextLine();
        char n=sc.next().charAt(0);
        int c=0;
        for(int i = 0; i < a.length(); i++){
            if(a.charAt(i)==n){
                c++;
            }
        }
        System.out.println(c);
    }
    
}
