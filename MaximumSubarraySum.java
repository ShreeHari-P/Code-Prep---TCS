import java.util.*;

public class MaximumSubarraySum{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = scan.nextInt();
        }

        int k = scan.nextInt();

        if(k > n || k <= 0){
            System.out.println("Invalid window size");
            return;
        }

        int sum = 0;

        for(int i = 0; i < k; i++){
            sum += arr[i];
        }

        int maxSum = sum;

        for(int i = k; i < n; i++){
            sum = sum - arr[i - k] + arr[i];

            if(sum > maxSum){
                maxSum = sum;
            }
        }

        System.out.println(maxSum);
        scan.close();
    }
}