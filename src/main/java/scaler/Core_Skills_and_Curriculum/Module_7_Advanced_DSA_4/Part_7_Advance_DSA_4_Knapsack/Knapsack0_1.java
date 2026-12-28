package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_7_Advance_DSA_4_Knapsack;

import javax.persistence.criteria.CriteriaBuilder;
import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. 0-1 Knapsack
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given two integer arrays A and B of size N each which represent values and weights associated with N items respectively.

Also given an integer C which represents knapsack capacity.

Find out the maximum value subset of A such that sum of the weights of this subset is smaller than or equal to C.

NOTE:

You cannot break an item, either pick the complete item, or don’t pick it (0-1 property).


Problem Constraints

1 <= N <= 103

1 <= C <= 103

1 <= A[i], B[i] <= 103



Input Format

First argument is an integer array A of size N denoting the values on N items.

Second argument is an integer array B of size N denoting the weights on N items.

Third argument is an integer C denoting the knapsack capacity.



Output Format

Return a single integer denoting the maximum value subset of A such that sum of the weights of this subset is smaller than or equal to C.



Example Input

Input 1:

 A = [60, 100, 120]
 B = [10, 20, 30]
 C = 50
Input 2:

 A = [10, 20, 30, 40]
 B = [12, 13, 15, 19]
 C = 10


Example Output

Output 1:

 220
Output 2:

 0


Example Explanation

Explanation 1:

 Taking items with weight 20 and 30 will give us the maximum value i.e 100 + 120 = 220
Explanation 2:

 Knapsack capacity is 10 but each item has weight greater than 10 so no items can be considered in the knapsack therefore answer is 0.
 */
public class Knapsack0_1 {
    public static void main(String[] args) {
        Knapsack0_1 knapsack01 = new Knapsack0_1();
        /*ArrayList<Integer> value = new ArrayList<>(Arrays.asList(60, 100, 120));
        ArrayList<Integer> weight = new ArrayList<>(Arrays.asList(10, 20, 30));
        int capacity = 50;*/
        ArrayList<Integer> value = new ArrayList<>(Arrays.asList(359,963,465,706,146,282,828,962,492));
        ArrayList<Integer> weight = new ArrayList<>(Arrays.asList(96,43,28,37,92,5,3,54,93));
        int capacity = 383;
        System.out.println("Return a single integer denoting the maximum value subset of A such that sum of the weights of this subset is smaller than or equal to C.\n" +
                "\n");
        int[][] dp = new int[value.size()+1][capacity+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        System.out.println(knapsack01.maxHappinessWithMemorlization(value,weight,capacity,value.size(),dp));
        System.out.println(knapsack01.maxHappinessWithTabulation(value,weight,capacity));
    }

    private int maxHappinessWithTabulation(ArrayList<Integer> value, ArrayList<Integer> weight, int capacity) {
        int n = value.size();
        int w = capacity;
        int[][] dp = new int[n+1][w+1];
        for(int i=0;i<=n;i++){
            for(int j=0;j<=w;j++){
                if(i == 0 || j == 0) dp[i][j] = 0;
                else{
                    int f1 = dp[i-1][j];
                    int f2 = 0;
                    if(j - weight.get(i-1)>=0){
                        f2 = value.get(i-1) + dp[i-1][j-weight.get(i-1)];
                    }
                    dp[i][j] = Integer.max(f1,f2);
                }
            }
        }

        return dp[n][w];
    }
    private int maxHappinessWithMemorlization(ArrayList<Integer> value, ArrayList<Integer> weight, int capacity,int noOfItem,int[][] dp){
        if(noOfItem ==0 || capacity == 0)
            return 0;
        if(dp[noOfItem][capacity]!=-1)
            return dp[noOfItem][capacity];
        int f1 = 0 + maxHappinessWithMemorlization(value,weight,capacity,noOfItem-1,dp);
        int f2 = 0;
        if(capacity - weight.get(noOfItem-1)>=0){
            f2 = value.get(noOfItem-1) + maxHappinessWithMemorlization(value,weight,(capacity-weight.get(noOfItem-1)),noOfItem-1,dp);
        }
        dp[noOfItem][capacity] = Integer.max(f1,f2);
        return Integer.max(f1,f2);
    }
    public int maxHappinessWithOptimalSolution(ArrayList<Integer> A, ArrayList<Integer> B, int C) {
        int n = A.size();
        int[] dp = new int[C+1];

        for(int i = 0; i < n; i++) {
            for(int j = C; j >= 0; j--) {
                int ns = dp[j];
                int s = B.get(i) <= j ? A.get(i) + dp[j-B.get(i)] : 0;
                dp[j] = Math.max(ns,s);
            }
        }
        return dp[C];
    }
}
