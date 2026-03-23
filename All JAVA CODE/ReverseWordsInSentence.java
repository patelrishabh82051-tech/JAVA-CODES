import java.util.Scanner;
import java.util.*;
public class ReverseWordsInSentence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        
        String a=sc.nextLine();
        String[] arr=a.split(" ");
        int nn=arr.length;
        for(int i = 0; i <nn  ; i++){
            String Word=arr[i];
            String rev="";
            for(int j=nn-1 ; j=0 ; j--){
                rev+=Word.charAt(j);
            }


        }
        System.out.println(rev);
    }
    
}
