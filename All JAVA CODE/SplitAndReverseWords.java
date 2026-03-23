import java.util.*;

public class SplitAndReverseWords {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("enter a string ");
        
        String a=sc.nextLine();
        String[] arr=a.split("\\s+");
        //Arrays.sort(arr);
       
        for(int i=0 ; i<arr.length ; i++){  
            String revStr="";
            for(int j=arr[i].length()-1 ; j>=0 ; j--){
                revStr=revStr+arr[i].charAt(j);
            }
            System.out.print(revStr+" ");
        }



    }
    
}
