package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_8_Advance_DSA_4_ApplicationsOfKnapsack;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. Coin Sum Infinite
Attempted
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given a set of coins A. In how many ways can you make sum B assuming you have infinite amount of each coin in the set.

NOTE:

Coins in set A will be unique. Expected space complexity of this problem is O(B).
The answer can overflow. So, return the answer % (106 + 7).


Problem Constraints

1 <= A <= 500
1 <= A[i] <= 1000
1 <= B <= 50000



Input Format

First argument is an integer array A representing the set.
Second argument is an integer B.



Output Format

Return an integer denoting the number of ways.



Example Input

Input 1:

 A = [1, 2, 3]
 B = 4
Input 2:

 A = [10]
 B = 10


Example Output

Output 1:

 4
Output 2:

 1


Example Explanation

Explanation 1:

 The 4 possible ways are:
 {1, 1, 1, 1}
 {1, 1, 2}
 {2, 2}
 {1, 3}
Explanation 2:

 There is only 1 way to make sum 10.
 */
public class CoinSumInfinite {
    public static void main(String[] args) {
        CoinSumInfinite infinite = new CoinSumInfinite();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3));
        int B = 4;
        System.out.println("Return an integer denoting the number of ways.");
        System.out.println(infinite.findTheNoOfWays(arr,B));
    }

    private int findTheNoOfWays(ArrayList<Integer> arr, int B) {
        int[] dp=new int[B+1];
        int MOD=1000007;
        dp[0]=1;
        for(int i=0;i<arr.size();i++){
            for(int j=arr.get(i);j<=B;j++){
                dp[j]=(dp[j]+dp[j-arr.get(i)])%MOD;
            }
        }
        return dp[B];
    }
}
