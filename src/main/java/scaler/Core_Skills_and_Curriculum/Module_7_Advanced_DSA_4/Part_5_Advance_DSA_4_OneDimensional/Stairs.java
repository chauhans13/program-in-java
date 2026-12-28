package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_5_Advance_DSA_4_OneDimensional;

import java.lang.reflect.Array;
import java.util.Arrays;

/*
Q1. Stairs
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are climbing a staircase and it takes A steps to reach the top.


Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?

Return the number of distinct ways modulo 1000000007



Problem Constraints

1 <= A <= 105



Input Format

The first and the only argument contains an integer A, the number of steps.



Output Format

Return an integer, representing the number of ways to reach the top.



Example Input

Input 1:

 A = 2
Input 2:

 A = 3


Example Output

Output 1:

 2
Output 2:

 3


Example Explanation

Explanation 1:

 Distinct ways to reach top: [1, 1], [2].
Explanation 2:

 Distinct ways to reach top: [1 1 1], [1 2], [2 1].
 */
public class Stairs {
    public static void main(String[] args) {

        Stairs stairs = new Stairs();
        int input = 2;
        System.out.println("Return an integer, representing the number of ways to reach the top.");
        int[] dp = new int[input+1];
        Arrays.fill(dp,-1);
        System.out.println(stairs.climbStairsRecursivley(input,dp));
        System.out.println(stairs.climbStairsIterative(input));


    }

    private int climbStairsIterative(int input) {
        int[] dp = new int[input+1];
        int mod = (int)1e9+7;
        Arrays.fill(dp,-1);
        dp[0] = 1;
        dp[1] = 1;
        for(int i=2;i<=input;i++){
            dp[i] = (dp[i-1] + dp[i-2])%mod;
        }
        return (dp[input]%mod);
    }

    private int climbStairsRecursivley(int input,int[] dp) {
        if(input <=1)
            return 1;
        if(dp[input]!=-1)
            return dp[input];
        dp[input] = climbStairsRecursivley(input-1,dp) + climbStairsRecursivley(input-2,dp);
        return dp[input];
    }
}
