import java.util.Scanner;
public class secondlargest{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements :");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int firstmax = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            if(arr[i] > firstmax){
                secondmax = firstmax;
                firstmax = arr[i];
            }
            else if(arr[i] > secondmax && arr[i] != firstmax){
                secondmax = arr[i];
            }

         }
         System.out.println("Second largest element is: " + secondmax);
        }
    }
