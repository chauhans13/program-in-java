package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_6_Advance_DSA_4_TwoDimensional;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. Min Sum Path in Triangle
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a triangle, find the minimum path sum from top to bottom. Each step you may move to adjacent numbers on the row below.








Adjacent numbers for jth column of ith row is jth and (j+1)th column of (i + 1)th row








Problem Constraints

|A| <= 1000

A[i] <= 1000



Input Format

First and only argument is the vector of vector A defining the given triangle



Output Format

Return the minimum sum



Example Input

Input 1:


A = [
         [2],
        [3, 4],
       [6, 5, 7],
      [4, 1, 8, 3]
    ]
Input 2:

 A = [ [1] ]


Example Output

Output 1:

 11
Output 2:

 1


Example Explanation

Explanation 1:

 The minimum path sum from top to bottom is 11 (i.e., 2 + 3 + 5 + 1 = 11).
Explanation 2:

 Only 2 can be collected.
 */
public class MinSumPathInTriangle {
    public static void main(String[] args) {
        MinSumPathInTriangle minSumPathInTriangle = new MinSumPathInTriangle();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(2)),
                new ArrayList<>(Arrays.asList(3, 4)),
                new ArrayList<>(Arrays.asList(6, 5, 7)),
                new ArrayList<>(Arrays.asList(4, 1, 8, 3))
        ));
        System.out.println(" find the minimum path sum from top to bottom.");
        int n = arr.size();
        int[] dp = new int[n];
        System.out.println(minSumPathInTriangle.minimumTotal_TOB(arr,0,0,dp));
        System.out.println(minSumPathInTriangle.minimumTotal_BOT(arr));
    }
    private int minimumTotal_BOT(ArrayList<ArrayList<Integer>> arr) {
        return 0;
    }
    private int minimumTotal_TOB(ArrayList<ArrayList<Integer>> arr, int i, int j, int[] dp) {

        return 0;//dp[i][j];
    }
}
