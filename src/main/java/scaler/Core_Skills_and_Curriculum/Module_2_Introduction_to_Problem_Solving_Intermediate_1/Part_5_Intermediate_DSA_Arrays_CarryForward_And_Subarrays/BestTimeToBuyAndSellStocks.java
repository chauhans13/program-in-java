package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_5_Intermediate_DSA_Arrays_CarryForward_And_Subarrays;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Say you have an array, A, for which the ith element is the price of a given stock on day i.
If you were only permitted to complete at most one transaction (ie, buy one and sell one share of the stock), design an algorithm to find the maximum profit.

Return the maximum possible profit.



Problem Constraints
0 <= A.size() <= 700000
1 <= A[i] <= 107



Input Format
The first and the only argument is an array of integers, A.


Output Format
Return an integer, representing the maximum possible profit.


Example Input
Input 1:
A = [1, 2]
Input 2:

A = [1, 4, 5, 2, 4]


Example Output
Output 1:
1
Output 2:

4


Example Explanation
Explanation 1:
Buy the stock on day 0, and sell it on day 1.
Explanation 2:

Buy the stock on day 0, and sell it on day 2.
 */
public class BestTimeToBuyAndSellStocks {
    public static void main(String[] args) {
        BestTimeToBuyAndSellStocks maxProfit = new BestTimeToBuyAndSellStocks();
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2)); // output 2
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 4, 5, 2, 4)); //output 5
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 1)); // output 0
        System.out.println("Max profit="+maxProfit.maxProfit(arr));
    }

    private int maxProfit(ArrayList<Integer> arr) {
        if(arr.size() ==0)
            return 0;
        int maxProfit = Integer.MIN_VALUE;
        int minPrice = Integer.MAX_VALUE;
       for(int i=0;i<arr.size();i++){
           minPrice = Math.min(minPrice, arr.get(i));
           maxProfit = Math.max(maxProfit, arr.get(i) - minPrice);
       }

        return maxProfit;
    }
}
