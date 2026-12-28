package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_2_Advance_DSA_3_Maths_Prime_Numbers;

import scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_9_Advance_DSA_Searching_1_BinarySearchOnArray.SortedInsertPosition;

/*
Q1. Sorted Permutation Rank
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a string A. Find the rank of the string amongst its permutations sorted lexicographically.
Assume that no characters are repeated.

Note: The answer might not fit in an integer, so return your answer % 1000003



Problem Constraints

1 <= |A| <= 1000



Input Format

First argument is a string A.



Output Format

Return an integer denoting the rank of the given string.



Example Input

Input 1:

A = "acb"
Input 2:

A = "a"


Example Output

Output 1:

2
Output 2:

1


Example Explanation

Explanation 1:

Given A = "acb".
The order permutations with letters 'a', 'c', and 'b' :
abc
acb
bac
bca
cab
cba
So, the rank of A is 2.
Explanation 2:

Given A = "a".
Rank is clearly 1.
 */
public class SortedPermutationRank {
    public static void main(String[] args) {
        SortedPermutationRank permutationRank = new SortedPermutationRank();
        String input = "acb";
        System.out.println("Return an integer denoting the rank of the given string="+permutationRank.findRank(input));
    }

    private int findRank(String input) {
        int rank = 0;
        int mod = 1000003;
        char[] arr = input.toCharArray();
        for(int i=0;i<arr.length;i++){
            int countSmaller = 0;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[i]){
                    countSmaller ++;
                }
            }
            rank +=(countSmaller *  fact(arr.length-i-1))%mod;
        }
        return (rank + 1) % mod;
    }

    public int fact(int n) {
        int mod = 1000003;
        if (n == 0 || n == 1) {
            return 1;
        }
        return (n * fact(n-1))%mod;
    }

}
