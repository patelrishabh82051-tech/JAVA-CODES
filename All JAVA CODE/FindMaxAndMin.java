import java.util.Scanner;
public class FindMaxAndMin {
    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int[] arr=new int[5];
            for(int i=0 ; i<5 ; i++){
                System.out.print("enter a number");
                arr[i]=sc.nextInt();
            }
            int max=arr[0];
            int min=arr[0];
            for(int i=0 ; i<5 ; i++){
                System.out.print(arr[i] + " ");
                if(max<arr[i]){
                    max=arr[i];
                }
                else if(min>arr[i]){
                    min=arr[i];
                }
            }
            System.out.println("max element is" + max);
            System.out.println("min element is" + min);
            
    }
    
    
}
