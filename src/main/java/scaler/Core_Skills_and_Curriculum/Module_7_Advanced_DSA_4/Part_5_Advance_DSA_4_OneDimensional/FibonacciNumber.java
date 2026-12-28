package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_5_Advance_DSA_4_OneDimensional;

import java.util.Arrays;
import java.util.Scanner;

/*
Q2. Fibonacci Number
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a positive integer A, write a program to find the Ath Fibonacci number.

In a Fibonacci series, each term is the sum of the previous two terms and the first two terms of the series are 0 and 1. i.e. f(0) = 0 and f(1) = 1. Hence, f(2) = 1, f(3) = 2, f(4) = 3 and so on.

NOTE: 0th term is 0. 1th term is 1 and so on.



Problem Constraints

0 <= A <= 44



Input Format

First and only argument is an integer A.



Output Format

Return an integer denoting the Ath Fibonacci number.



Example Input

Input 1:

 A = 4
Input 2:

 A = 6


Example Output

Output 1:

 3
Output 2:

 8


Example Explanation

Explanation 1:

 Terms of Fibonacci series are: 0, 1, 1, 2, 3, 5, 8, 13, 21 and so on.
 0th term is 0 So, 4th term of Fibonacci series is 3.
Explanation 2:

 6th term of Fibonacci series is 8.
 */
public class FibonacciNumber {
    public static void main(String[] args) {
        // YOUR CODE GOES HERE
        // Please take input and print output to standard input/output (stdin/stdout)
        // DO NOT USE ARGUMENTS FOR INPUTS
        // E.g. 'Scanner' for input & 'System.out' for output
        FibonacciNumber number = new FibonacciNumber();

        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        System.out.println("Return an integer denoting the Ath Fibonacci number.");
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(number.fibonacciSerices(n,dp));
    }

    private int fibonacciSerices(int n, int[] dp) {
        if(n<=1)
            return n;
        if(dp[n]!= -1)
            return dp[n];
        dp[n] = fibonacciSerices(n-1,dp) + fibonacciSerices(n-2,dp);
        return dp[n];
    }
}
