package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_5_Advance_DSA_4_OneDimensional;

import java.util.Arrays;

/*
Q3. Minimum Number of Squares
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an integer A. Return minimum count of numbers, sum of whose squares is equal to A.



Problem Constraints

1 <= A <= 105



Input Format

First and only argument is an integer A.



Output Format

Return an integer denoting the minimum count.



Example Input

Input 1:

 A = 6
Input 2:

 A = 5


Example Output

Output 1:

 3
Output 2:

 2


Example Explanation

Explanation 1:

 Possible combinations are : (12 + 12 + 12 + 12 + 12 + 12) and (12 + 12 + 22).
 Minimum count of numbers, sum of whose squares is 6 is 3.
Explanation 2:

 We can represent 5 using only 2 numbers i.e. 12 + 22 = 5
 */
public class MinimumNumberOfSquares {
    public static void main(String[] args) {
        MinimumNumberOfSquares squares = new MinimumNumberOfSquares();
        int n = 6;
        System.out.println("Given an integer A. Return minimum count of numbers, sum of whose squares is equal to A.");
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println(squares.countMinSquaresRecr(n,dp));
        System.out.println(squares.countMinSquares(n));
    }

    private int countMinSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        dp[0] =0;

        for(int i=1;i<=n;i++){
            int res = Integer.MAX_VALUE;
            for(int x=1;x*x<=i;x++) {
                res = Integer.min(res, dp[i -x*x]);
            }
            dp[i] = res +1;
        }

        return dp[n];
    }


    private int countMinSquaresRecr(int n, int[] dp) {
        if(n==0)
            return 0;
        if(dp[n]!=-1)
            return dp[n];
        int res = Integer.MAX_VALUE;
        for(int i=1;i*1<=n;i++){
            res = Integer.min(res,countMinSquaresRecr(n-i*i,dp));
        }
        dp[n] = res +1;
        return dp[n];
    }
}
