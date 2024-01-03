package scaler.A_General.string;

import java.util.*;
/*
  Sequence String
  - You are given string A and integer array B, each of size N. Each element in array denote the cost of
    corresponding character of A.
  - You have chose a subsequence of String A equal to String C, Such that cost is minimum. The cost of
    subsequence would be sum of cost of individual character chosen from A.

    Problem Constrains
    1 <= N, |C| <=1500
    1 <= B[i], <=1000000
    All string consist of lower case english alphabets

    Example:
       Question: 1
        A = "abbaba", B= {3,5,2,4,1,1}, C="ab"
        output: 4
       Question: 2
        A = "abc", B= {1, 2, 3}, C="bca"
        output: -1
 */
public class MinimumCostSubsequence {
    public static int minCost(String A, int[] B, String C) {
        int n = A.length();
        int m = C.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE / 2);
        }

        dp[0][0] = 0;

        for (int i = 1; i <= m; i++) {
            char c = C.charAt(i - 1);
            for (int j = 1; j <= n; j++) {
                char a = A.charAt(j - 1);
                if (a == c) {
                    for (int k = 0; k < j; k++) {
                        dp[i][j] = Math.min(dp[i][j], dp[i - 1][k] + B[j - 1]);
                    }
                }
            }
        }

        int result = Integer.MAX_VALUE;
        for (int i = 0; i <= n; i++) {
            result = Math.min(result, dp[m][i]);
        }

        return (result >= Integer.MAX_VALUE / 2) ? -1 : result;
    }

    public static void main(String[] args) {
        // Test cases
        String A1 = "abbaba";
        int[] B1 = {3, 5, 2, 4, 1, 1};
        String C1 = "ab";
        System.out.println("Output for A1, B1, C1: " + minCost(A1, B1, C1)); // Expected output: 4

        String A2 = "abc";
        int[] B2 = {1, 2, 3};
        String C2 = "bca";
        System.out.println("Output for A2, B2, C2: " + minCost(A2, B2, C2)); // Expected output: -1
    }
}
