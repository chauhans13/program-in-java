package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_6_Advance_DSA_4_TwoDimensional;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. Max Sum Without Adjacent Elements
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a 2 x N grid of integers, A, your task is to choose numbers from the grid such that sum of these numbers is maximized.
However, you cannot choose two numbers that are adjacent horizontally, vertically, or diagonally.

Return the maximum possible sum.

Note: You are allowed to choose more than 2 numbers from the grid.


Problem Constraints

1 <= N <= 20000
1 <= A[i] <= 2000


Input Format

The first and the only argument of input contains a 2d matrix, A.


Output Format

Return an integer, representing the maximum possible sum.


Example Input

Input 1:

 A = [
        [1]
        [2]
     ]
Input 2:

 A = [
        [1, 2, 3, 4]
        [2, 3, 4, 5]
     ]


Example Output

Output 1:

 2
Output 2:

 8


Example Explanation

Explanation 1:

 We will choose 2 (From 2nd row 1st column).
Explanation 2:

 We will choose 3 (From 2nd row 2nd column) and 5 (From 2nd row 4th column).
 */
public class MaxSumWithoutAdjacentElements {
    public static void main(String[] args) {
        MaxSumWithoutAdjacentElements adjacentElements = new MaxSumWithoutAdjacentElements();
        /*ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                                                new ArrayList<>(Arrays.asList(1, 2, 3, 4)),
                                            new ArrayList<>(Arrays.asList(2, 3, 4, 5))
        ));*/
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(28)),
                new ArrayList<>(Arrays.asList(18))
        ));
        System.out.println("Return an integer, representing the maximum possible sum");
        int n = arr.get(0).size();
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        int[] maxArr = new int[n];
        for(int i=0;i<n;i++){
            maxArr[i] = Integer.max(arr.get(0).get(i),arr.get(1).get(i));
        }
        System.out.println(adjacentElements.adjacentUsingMemoization(maxArr,n-1,dp));
        System.out.println(adjacentElements.adjacentTabulation(arr));
    }

    private int adjacentUsingMemoization(int[] arr,int idx,int[] dp) {
        if(idx<0) return 0;
        if(dp[idx] !=-1) return dp[idx];
        int f1 = 0 + adjacentUsingMemoization(arr,idx-1,dp);
        int f2 = arr[idx] + adjacentUsingMemoization(arr,idx-2,dp);
        dp[idx] = Integer.max(f1,f2);
        return dp[idx];
    }

    private int adjacentTabulation(ArrayList<ArrayList<Integer>> arr) {
        int n = arr.get(0).size();
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        int[] maxArr = new int[n];
        for(int i=0;i<n;i++){
            maxArr[i] = Integer.max(arr.get(0).get(i),arr.get(1).get(i));
        }
        if(maxArr.length==1)
            return Integer.max(0,maxArr[0]);
        dp[0] = Integer.max(0,maxArr[0]);
        dp[1] = Integer.max(dp[0],maxArr[1]);
        for(int i=2;i<maxArr.length;i++){
            dp[i] = Integer.max(dp[i-1],maxArr[i]+dp[i-2]);
        }
    return dp[n-1];
    }
}
