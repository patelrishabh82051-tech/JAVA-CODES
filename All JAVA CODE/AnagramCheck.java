import java.util.*;
import java.util.Scanner;


public class AnagramCheck {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        String a=sc.nextLine();
        String b=sc.nextLine();
        char[] arr=a.toCharArray() , brr=b.toCharArray();
        Arrays.sort(arr);
        Arrays.sort(brr);
        if(Arrays.equals(arr, brr)){
                System.out.println("anagram");
        }
        else{
            System.out.println("not anagram");
        }


    }
    
}
