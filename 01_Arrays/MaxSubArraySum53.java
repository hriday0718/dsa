import java.util.*;
public class MaxSubArraySum53{
    public static int bruteForce(int []nums){
        int maxSum = Integer.MIN_VALUE;
        for(int st = 0;st < nums.length;st++){
            int currSum = 0;
            for(int end = st;end < nums.length;end++){
                currSum += nums[end];
                maxSum = Math.max(maxSum,currSum);
            }
        }return maxSum;
    }public static int kadensAlgo(int []nums){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for(int i = 0;i < nums.length;i++){
            currSum += nums[i];
            maxSum = Math.max(maxSum, currSum);
            if(currSum < 0){
                currSum = 0;
            }
        }return maxSum;
    }public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the length of the array : ");
        int n = sc.nextInt();
        int A[] = new int[n];
        System.out.println("Enter the Array elements : ");
        for (int i = 0;i < n;i++){
            A[i] = sc.nextInt();
        }int bf = bruteForce(A);
        int ka = kadensAlgo(A);
        System.out.println("The maximum Subarray sum from brute force approach is : " + bf);
        System.out.println("The maximum Subarray sum from Kaden's Algorithm approach is : " + ka);
        sc.close();
    }
}