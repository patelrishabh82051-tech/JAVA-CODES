import java.util.*;
import java.util.Scanner;


public class ReplaceSpaceWithHyphen {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        String a=sc.nextLine();
        String result="";
        for(int i = 0; i < a.length(); i++){
            System.out.println(a.charAt(i) +" == "+ (int)a.charAt(i));
            if(a.charAt(i)==' '){
                result+='-';
            }
            else{
                result+=a.charAt(i);
            }
            
        }
        System.out.println(result);

    }
    
}
