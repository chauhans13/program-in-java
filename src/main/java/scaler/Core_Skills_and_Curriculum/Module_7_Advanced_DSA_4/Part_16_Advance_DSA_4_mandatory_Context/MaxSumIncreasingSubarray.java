package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_16_Advance_DSA_4_mandatory_Context;
/*
the chef goal is determine maximum possible sum of the weight of the tricklty increase subarray. can you assist the chef by write the function that return the maximum possible sum of an strictly increase subarray form the given array ingredient weights.

A=[a,2,3,4,5]
output = 15
A=[9,9,4,2]
output: 9
 */
public class MaxSumIncreasingSubarray {

    public static int maxSumIncreasingSubarray(int[] A) {
        if (A == null || A.length == 0) {
            return 0;
        }

        int n = A.length;
        int[] dp = new int[n]; // dp[i] stores the maximum sum of a strictly increasing subarray ending at index i
        dp[0] = A[0]; // Initialize the first element
        int maxSum = dp[0]; // Track the maximum sum found so far

        for (int i = 1; i < n; i++) {
            dp[i] = A[i]; // Start with the current element
            if (A[i] > A[i - 1]) {
                dp[i] += dp[i - 1]; // Extend the strictly increasing subarray
            }
            maxSum = Math.max(maxSum, dp[i]); // Update the maximum sum
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] A1 = {1, 2, 3, 4, 5};
        System.out.println(maxSumIncreasingSubarray(A1)); // Output: 15

        int[] A2 = {9, 9, 4, 2};
        System.out.println(maxSumIncreasingSubarray(A2)); // Output: 9

        int[] A3 = {5, 1, 2, 3, 4};
        System.out.println(maxSumIncreasingSubarray(A3)); // Output: 10

        int[] A4 = {10};
        System.out.println(maxSumIncreasingSubarray(A4)); // Output: 10
    }
}