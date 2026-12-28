import java.util.*;

public class SingleElement540 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();

        int A[] = new int[n];

        System.out.println("Enter the elements of the array : ");

        for(int i = 0; i < n; i++){
            A[i] = sc.nextInt();
        }

        int result = 0;

        if(n == 1){
            result = A[0];
        }
        else{
            int st = 0, end = n-1;

            while(st <= end){

                int mid = st + (end-st)/2;

                if(mid == 0 && A[mid] != A[1]){
                    result = A[mid];
                    break;
                }
                else if(mid == n-1 && A[mid] != A[n-2]){
                    result = A[mid];
                    break;
                }
                else if(mid != 0 && mid != n-1 &&
                        A[mid-1] != A[mid] && A[mid] != A[mid+1]){
                    result = A[mid];
                    break;
                }

                if(mid % 2 == 0){

                    if(A[mid-1] == A[mid]){
                        end = mid-1;
                    }
                    else{
                        st = mid+1;
                    }

                }
                else{

                    if(A[mid-1] == A[mid]){
                        st = mid+1;
                    }
                    else{
                        end = mid-1;
                    }
                }
            }
        }

        System.out.println("The Single non-duplicate element is : " + result);

        sc.close();
    }
}