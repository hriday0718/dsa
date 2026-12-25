import java.util.*;/**
 * MergeArrays88
 */
public class MergeArrays88 {

    public static void main(String args []){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the size of array one : ");
        int m = sc.nextInt();
        System.out.print("Enter the size of array two : ");
        int n = sc.nextInt();
        int arr1[] = new int[m+n];
        int arr2[] = new int[n];
        System.out.println("Enter array one elements : ");
        for (int i = 0 ; i < m ;i ++){
            arr1[i] = sc.nextInt();
        }System.out.println("Enter array two elements : ");
        for (int i = 0 ; i < n ;i ++){
            arr2[i] = sc.nextInt();
        }int idx = m+n-1;
        int i = m-1;
        int j = n-1;
        while(i >= 0 && j >= 0){
            if (arr1[i] >= arr2[j]){
                arr1[idx--] = arr1[i--];
            }else{
                arr1[idx--] = arr2[j--];
            }
        }while(j >= 0){
            arr1[idx--] = arr2[j--];
        }System.out.println("The merged array is : " + Arrays.toString(arr1));
        sc.close();
    }
}