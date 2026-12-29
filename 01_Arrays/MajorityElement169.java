import java.util.*;
public class MajorityElement169 {
    public static int bruteForce(int[] nums) {
        int n = nums.length;
        for(int i = 0; i < n; i++) {
            int freq = 0;
            for(int j = 0; j < n; j++) {
                if(nums[i] == nums[j]) {
                    freq++;
                }
            }
            if(freq > n/2) {
                return nums[i];
            }
        }
        return -1;
    }
    public static int sortingApproach(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int freq = 1, ans = nums[0];

        for(int i = 1; i < n; i++) {
            if(nums[i] == nums[i-1]) {
                freq++;
            } else {
                freq = 1;
                ans = nums[i];
            }
            if(freq > n/2) {
                ans = nums[i];
                break;
            }
        }
        return ans;
    }
    public static int middleElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length/2];
    }
    public static int mooreVoting(int[] nums) {
        int freq = 0, ans = 0;
        for(int i = 0; i < nums.length; i++) {
            if(freq == 0) {
                ans = nums[i];
            }
            if(ans == nums[i]) {
                freq++;
            } else {
                freq--;
            }
        }
        return ans;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter the array elements:");
        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println("\nChoose an approach:");
        System.out.println("1. Brute Force");
        System.out.println("2. Sorting + Frequency Counting");
        System.out.println("3. Sorting + Middle Element");
        System.out.println("4. Moore's Voting Algorithm");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        int ans = -1;
        switch(choice) {
            case 1:
                ans = bruteForce(nums);
                break;
            case 2:
                ans = sortingApproach(nums);
                break;
            case 3:
                ans = middleElement(nums);
                break;
            case 4:
                ans = mooreVoting(nums);
                break;
            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }
        System.out.println("Majority Element: " + ans);
        sc.close();
    }
}