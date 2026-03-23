import java.util.Scanner;
import java.util.*;
public class RemoveSpaces {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        String a=sc.nextLine();
        int b=a.length();
        String c="";
        for(int i=0 ; i<b ; i++){
            if(a.charAt(i)!=' '){
                c+=a.charAt(i);

            }
        }
        System.out.println("without space number ; "+ "  " + c);
    }
    
}
