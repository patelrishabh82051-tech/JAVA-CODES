import java.util.*;

public class LongestWord {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string  : ");
        String a=sc.nextLine();
        String[] arr=a.split("\\s+");
        int co=0;
        String ll="";
        for(int i=0 ; i<arr.length ; i++){
            System.out.println(arr[i].length());
            if(arr[i].length()>ll.length()){
                ll=arr[i];
            }

            }    
        System.out.println(ll);                                                                         
            
        }
    }
    

