import java.util.*;
public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string name to check palindrom : ");
        String a=sc.next();
        int b=a.length();
        int flag=0;
        for(int i=0 ; i<b ; i++){
            System.out.print(a.charAt(i));
            if(a.charAt(i) != a.charAt(b-i-1)){
                flag=1;
                break;
            
            }
            
        }
        if(flag==1){
            System.out.println("not pal");
        }
        else{
            System.out.println("pal");
        }

    }
    
}
