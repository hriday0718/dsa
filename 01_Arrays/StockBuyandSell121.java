import java.util.*;
public class StockBuyandSell121{
    public static int Profit(int [] prices){
        int pmin = prices[0];
        int profit = 0;
        for (int i = 0;i < prices.length;i++){
            if(prices[i] < pmin){
                pmin = prices[i];
            }else if((prices[i]-pmin) > profit){
                profit = prices[i]-pmin;
            }
        }return profit;
    }public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the number of days : ");
        int n = sc.nextInt();
        System.out.println("Enter the stock value as per the day : ");
        int A[] = new int[n];
        for (int i = 0;i < n;i++){
            A[i] = sc.nextInt();
        }int result = Profit(A);
        System.out.println("The maximum profit is " + result);
        sc.close();
    }
}