package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_6_Advance_DSA_4_TwoDimensional;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Min Sum Path in Matrix
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a M x N grid A of integers, find a path from top left to bottom right which minimizes the sum of all numbers along its path.

Return the minimum sum of the path.

NOTE: You can only move either down or right at any point in time.



Problem Constraints

1 <= M, N <= 2000

-1000 <= A[i][j] <= 1000



Input Format

First and only argument is a 2-D grid A.



Output Format

Return an integer denoting the minimum sum of the path.



Example Input

Input 1:

 A = [
       [1, 3, 2]
       [4, 3, 1]
       [5, 6, 1]
     ]
Input 2:

 A = [
       [1, -3, 2]
       [2, 5, 10]
       [5, -5, 1]
     ]


Example Output

Output 1:

 8
Output 2:

 -1


Example Explanation

Explanation 1:

 The path will be: 1 -> 3 -> 2 -> 1 -> 1.
Input 2:

 The path will be: 1 -> -3 -> 5 -> -5 -> 1.
 */
public class MinSumPathInMatrix {
    public static void main(String[] args) {
        MinSumPathInMatrix matrix = new MinSumPathInMatrix();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 3, 2)),
                new ArrayList<>(Arrays.asList(4, 3, 1)),
               new ArrayList<>(Arrays.asList(5, 6, 1))
        ));
        System.out.println("find a path from top left to bottom right which minimizes the sum of all numbers along its path");
        int n = arr.size();
        int m = arr.get(0).size();
        int[][] dp = new int[n][m];
        for(int[] row:dp)
            Arrays.fill(row,-1);

        System.out.println(matrix.minPathSumUsingMemoired(arr,0,0,dp));
        System.out.println(matrix.minPathSumUsingTabulried(arr));
    }

    private int minPathSumUsingTabulried(ArrayList<ArrayList<Integer>> arr) {
        int n = arr.size();
        int m = arr.get(0).size();
        int[][] dp = new int[n][m];
        dp[0][0] = arr.get(0).get(0);
        // Fill the first row
        for(int j=1;j<m;j++){
            dp[0][j] += dp[0][j-1] + arr.get(0).get(j);
        }
        // Fill the first column
        for(int i=1;i<n;i++){
            dp[i][0] = dp[i-1][0] + arr.get(i).get(0);
        }
        // Fill the rest of the DP table
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                dp[i][j] = arr.get(i).get(j) + Math.min(dp[i-1][j],dp[i][j-1]);
            }
        }
        return dp[n-1][m-1];
    }

    private int minPathSumUsingMemoired(ArrayList<ArrayList<Integer>> arr,int row,int col,int[][] dp) {
        if(row==arr.size()-1 && col==arr.get(0).size()-1)
            return arr.get(row).get(col);
        // If out of bounds
        if (row >= arr.size() || col >= arr.get(0).size())
            return Integer.MAX_VALUE;

        if(dp[row][col]!=-1)
            return dp[row][col];
        int right = minPathSumUsingMemoired(arr,row,col+1,dp);
        int down = minPathSumUsingMemoired(arr,row+1,col,dp);
        dp[row][col] = arr.get(row).get(col)+Integer.min(right,down);
        return dp[row][col];
    }
}
