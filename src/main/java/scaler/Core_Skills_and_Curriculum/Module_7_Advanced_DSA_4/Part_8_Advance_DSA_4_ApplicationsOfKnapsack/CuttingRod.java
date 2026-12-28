package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_8_Advance_DSA_4_ApplicationsOfKnapsack;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Cutting a Rod
Solved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a rod of length N units and an array A of size N denotes prices that contains prices of all pieces of size 1 to N.

Find and return the maximum value that can be obtained by cutting up the rod and selling the pieces.



Problem Constraints

1 <= N <= 1000

0 <= A[i] <= 106



Input Format

First and only argument is an integer array A of size N.



Output Format

Return an integer denoting the maximum value that can be obtained by cutting up the rod and selling the pieces.



Example Input

Input 1:

 A = [3, 4, 1, 6, 2]
Input 2:

 A = [1, 5, 2, 5, 6]


Example Output

Output 1:

 15
Output 2:

 11


Example Explanation

Explanation 1:

 Cut the rod of length 5 into 5 rods of length (1, 1, 1, 1, 1) and sell them for (3 + 3 + 3 + 3 + 3) = 15.
Explanation 2:

 Cut the rod of length 5 into 3 rods of length (2, 2, 1) and sell them for (5 + 5 + 1) = 11.
 */
public class CuttingRod {
    public static void main(String[] args) {
    CuttingRod cuttingRod = new CuttingRod();
    ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 4, 1, 6, 2));
        System.out.println("Return an integer denoting the maximum value that can be obtained by cutting up the rod and selling the pieces.");
        System.out.println(cuttingRod.solve(arr));
    }
    public int solve(ArrayList<Integer> A) {
        int n = A.size();
        int[] dp = new int[n+1];
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                dp[i] = Math.max(dp[i], A.get(j-1) + dp[i-j]);
            }
        }
        return dp[n];
    }
}
