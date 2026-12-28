import java.util.*;
public class Pow50{
    public static double MyPow(double x,int n){
        return n >= 0 ? qpow(x,n):1/qpow(x,-(long)n);
    }public static double qpow(double a,long n){
        double ans = 1;
        for (;n > 0;n >>= 1){
            if ((n & 1)==1){
                ans *= a;
            }a *= a;
        }return ans;
    }public static void main(String args []){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the number x : ");
        double  x = sc.nextDouble();
        System.out.print("Enter the power n : ");
        int n = sc.nextInt();
        double result = MyPow(x, n);
        System.out.println("The number " + x + " raised to the power " + n + " is : " + result);
        sc.close();
    }
}