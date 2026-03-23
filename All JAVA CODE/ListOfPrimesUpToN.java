import java.util.*;

public class ListOfPrimesUpToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        int[] arr = new int[a];

        // Fill array
        for(int i = 0; i < a; i++) {
            arr[i] = i + 1;
        }

        // Prime check
        for(int i = 0; i < a; i++) {
            int num = arr[i];
            int c = 0; // reset count

            for(int j = 1; j <= num; j++) {
                if(num % j == 0) {
                    c++;
                }
            }

            if(c == 2) {
                System.out.println(num);
            }
        }
    }
}