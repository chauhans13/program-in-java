package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_8_Advance_DSA_4_ApplicationsOfKnapsack;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q3. 0-1 Knapsack II
Attempted
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given two integer arrays A and B of size N each which represent values and weights associated with N items respectively.

Also given an integer C which represents knapsack capacity.

Find out the maximum value subset of A such that sum of the weights of this subset is smaller than or equal to C.

NOTE: You cannot break an item, either pick the complete item, or don’t pick it (0-1 property).



Problem Constraints

1 <= N <= 500

1 <= C, B[i] <= 106

1 <= A[i] <= 50



Input Format

First argument is an integer array A of size N denoting the values on N items.

Second argument is an integer array B of size N denoting the weights on N items.

Third argument is an integer C denoting the knapsack capacity.



Output Format

Return a single integer denoting the maximum value subset of A such that sum of the weights of this subset is smaller than or equal to C.



Example Input

Input 1:

 A = [6, 10, 12]
 B = [10, 20, 30]
 C = 50
Input 2:

 A = [1, 3, 2, 4]
 B = [12, 13, 15, 19]
 C = 10


Example Output

Output 1:

 22
Output 2:

 0


Example Explanation

Explanation 1:

 Taking items with weight 20 and 30 will give us the maximum value i.e 10 + 12 = 22
Explanation 2:

 Knapsack capacity is 10 but each item has weight greater than 10 so no items can be considered in the knapsack therefore answer is 0.
 */
public class KnapsackII_0_1 {
    public static void main(String[] args) {
        KnapsackII_0_1 knapsackII01 = new KnapsackII_0_1();
        ArrayList<Integer> value = new ArrayList(Arrays.asList(6, 10, 12));
        ArrayList<Integer> weight = new ArrayList<>(Arrays.asList(10, 20, 30));
        int capacity = 50;
        System.out.println("Return a single integer denoting the maximum value subset of A such that sum of the weights of this subset is smaller than or equal to C.");
        System.out.println(knapsackII01.findMaximumSumOfSubset(value,weight,capacity));

    }

    private int findMaximumSumOfSubset(ArrayList<Integer> value, ArrayList<Integer> weight, int capacity) {
        int[] dp=new int[capacity+1];
        dp[0]=0;
        for(int i=0;i<value.size();i++){
                // Iterate over the knapsack capacities in reverse to avoid reuse of the same item
            for (int j = capacity; j >= weight.get(i); j--) {
                // Check if the current item can be included in the knapsack
                dp[j] = Math.max(dp[j], dp[j - weight.get(i)] + value.get(i));
            }
        }
        return dp[capacity];

    }
}
