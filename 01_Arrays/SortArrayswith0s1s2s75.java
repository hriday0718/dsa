import java.util.*;
public class SortArrayswith0s1s2s75{
    public static void brute(int []nums){
        Arrays.sort(nums);
        System.out.println("Sorted array by in-built sort method is : " + Arrays.toString(nums));
    }
    public static void bruteForce(int[] nums) {
        int n = nums.length;
        int count0 = 0 ,count1 = 0,count2 = 0;
        for(int i = 0;i < n;i++){
            if(nums[i] == 0){
                count0++;
            }else if(nums[i] == 1){
                count1++;
            }else{
                count2++;
            }
        }int idx = 0;
        for(int i = 0;i < count0;i++){
            nums[idx++] = 0;
        }for(int i = 0;i < count1;i++){
            nums[idx++] = 1;
        }for(int i = 0;i < count2;i++){
            nums[idx++] = 2;
        }System.out.println("The sorted elements by brute force method are : " + Arrays.toString(nums));
    }public static void swap(int []arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void dnfApproach(int[] nums) {
        int n = nums.length;
        int low = 0 ,mid = 0,high = n-1;
        while (mid <= high){
            if(nums[mid] == 0){
                swap(nums,low,mid);
                mid++;low++;
            }else if(nums[mid] == 1){
                mid++;
            }else{
                swap(nums,high,mid);
                high--;
            }
        }System.out.println("The sorted elements by dnf approach are : " + Arrays.toString(nums));
    }public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the length of the array of elements : ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the array of elements : ");
        for (int i = 0;i < n;i++){
            a[i] = sc.nextInt();
        }brute(a);
        bruteForce(a);
        dnfApproach(a);
        sc.close();
    } 
}
