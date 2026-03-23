import java.util.Scanner;
import java.util.*;
public class ConvertToUpperCase {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        String a=sc.nextLine();
        int n=a.length();
        String result="";
        for(int i=0 ; i<n ; i++){
            char c = a.charAt(i);
            if(c>='a' && c<='z'){
                    result+=(char)(c-32);
            }
            else{
                result+=c;
            }
        }
        System.out.println(result);
    }
    
}
