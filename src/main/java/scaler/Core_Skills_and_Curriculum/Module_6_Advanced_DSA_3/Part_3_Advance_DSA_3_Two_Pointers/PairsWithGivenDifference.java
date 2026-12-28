package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_3_Advance_DSA_3_Two_Pointers;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q4. Pairs with Given Difference
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an one-dimensional integer array A of size N and an integer B.

Count all distinct pairs with difference equal to B.

Here a pair is defined as an integer pair (x, y), where x and y are both numbers in the array and their absolute difference is B.



Problem Constraints

1 <= N <= 104

0 <= A[i], B <= 105



Input Format

First argument is an one-dimensional integer array A of size N.

Second argument is an integer B.



Output Format

Return an integer denoting the count of all distinct pairs with difference equal to B.



Example Input

Input 1:

 A = [1, 5, 3, 4, 2]
 B = 3
Input 2:

 A = [8, 12, 16, 4, 0, 20]
 B = 4
Input 3:

 A = [1, 1, 1, 2, 2]
 B = 0


Example Output

Output 1:

 2
Output 2:

 5
Output 3:

 2


Example Explanation

Explanation 1:

 There are 2 unique pairs with difference 3, the pairs are {1, 4} and {5, 2}
Explanation 2:

 There are 5 unique pairs with difference 4, the pairs are {0, 4}, {4, 8}, {8, 12}, {12, 16} and {16, 20}
Explanation 3:

 There are 2 unique pairs with difference 0, the pairs are {1, 1} and {2, 2}.
 */
public class PairsWithGivenDifference {
    public static void main(String[] args) {
        PairsWithGivenDifference givenDifference = new PairsWithGivenDifference();
        int[] A = {1, 5, 3, 4, 2};
        int B = 3;
        System.out.println("Return an integer denoting the count of all distinct pairs with difference equal to B.");
        System.out.println(givenDifference.countAllDistinctPairsWithDifferenceEqalToGivenSum(A,B));
    }

    private int countAllDistinctPairsWithDifferenceEqalToGivenSum(int[] A, int B) {
        int n = A.length;
        Arrays.sort(A);
        int p1 = 0;
        int p2 = 1;
        int count = 0;
        while (p2 < n) {
            int diff = A[p2] - A[p1];
            if (diff == B) {
                count++;

            // since elements can be repeating and we do not count that. We move both our pointers to elements that are unique.

                int x = A[p1];
                int y = A[p2];
                while (p1 < n && A[p1] == x) {
                    p1++;
                }
                while (p2 < n && A[p2] == y) {
                    p2++;
                }
                if (p1 == p2) {
                    p2++;
                }
            }
            else if (diff > B) {
                p1++;
                if (p1 == p2) {
                    p2++;
                }
            }
            else {
                p2++;
            }
        }
        return count;
    }


}
