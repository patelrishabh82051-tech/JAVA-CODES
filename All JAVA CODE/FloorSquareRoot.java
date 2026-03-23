import java.util.Scanner;

public class FloorSquareRoot {
    public static void sqrt(int n){
        int c=0;
        for(int i=1 ; i*i<=n ; i++){
            c++;
            
        }
        System.out.println(c);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sqrt(n);

        
    }
    
}
