import java.util.*;
public class TwoSum167II{
    public static int[] bruteForce(int []nums ,int target){
        for (int i = 0;i < nums.length;i++){
            for(int j = i+1;j < nums.length;j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i+1,j+1};
                }
            }
        }return new int[]{-1,-1};
    }public static int[] optimisedApprach(int []nums,int target){
        int i = 0;
        int j = nums.length-1;
        while(i < j){
            int PS = nums[i] + nums[j];
            if(PS > target){
                j--;
            }else if(PS < target){
                i++;
            }else{
                return new int[]{i+1,j+1};
            }
        }return new int[]{-1,-1};
    }public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements : ");
        int n = sc.nextInt();
        int A[] = new int[n];
        System.out.println("Enter the elements of the array : ");
        for (int i = 0;i < n;i++){
            A[i] = sc.nextInt();
        }System.out.print("Enter the target sum value : ");
        int t = sc.nextInt();
        int[] bf = bruteForce(A , t);
        int[] oa = optimisedApprach(A , t);
        System.out.println("The index of the required elements via brute force approach is : " + Arrays.toString(bf));
        System.out.println("The index of the required elements via optimised approach is : " + Arrays.toString(oa));
        sc.close();
    }
}