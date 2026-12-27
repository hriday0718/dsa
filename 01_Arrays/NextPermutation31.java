import java.util.*;
public class NextPermutation31{
    public static void swap(int []A,int left,int right){
        int temp = A[left];
        A[left] = A[right];
        A[right] = temp;   
        return;    
    }
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of array elements : ");
        int n = sc.nextInt();
        System.out.print("Enter the array elements : ");
        int A[] = new int[n];
        for(int i = 0;i < n;i++){
            A[i] = sc.nextInt();
        }int piv = -1;
        for(int i = n-2;i >= 0;i--){
            if(A[i] < A[i+1]){
                piv = i;
                break;
            }
        }if(piv == -1){
            int left = piv+1;
            int right = n-1;
            while(left < right){
                swap(A,left,right);
                left++;
                right--;
            }
        }else{
            for(int i = n-1;i>piv;i--){
                if(A[i] > A[piv]){
                    swap(A,i,piv);
                    break;
                }
            }int i = piv+1;
            int j = n-1;
            while(i < j){
                swap(A,i,j);
                i++;
                j--;
            }
        }System.out.println(Arrays.toString(A));
        sc.close();
    }
}