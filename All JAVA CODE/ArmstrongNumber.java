import java.util.*;

public class ArmstrongNumber {

    // count digits
    public static int arison(int n){
        int c = 0;
        while(n != 0){
            c++;
            n = n / 10;
        }
        return c;
    }

    public static void arm(int n) {
        int original = n;
        int ar = 0;
        int sum = arison(n);
  
        while(n != 0){
            int f = n % 10;
            ar += (int)Math.pow(f, sum); // fixed
            n = n / 10; // fixed
        }

        System.out.println(ar);

        if(original == ar){ // fixed
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();

        arm(n);
    }
}