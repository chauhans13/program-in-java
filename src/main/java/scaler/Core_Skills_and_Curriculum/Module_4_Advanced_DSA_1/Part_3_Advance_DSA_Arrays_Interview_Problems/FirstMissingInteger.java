package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_3_Advance_DSA_Arrays_Interview_Problems;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Given an unsorted integer array, A of size N. Find the first missing positive integer.

Note: Your algorithm should run in O(n) time and use constant space.



Problem Constraints
1 <= N <= 1000000

-109 <= A[i] <= 109



Input Format
First argument is an integer array A.



Output Format
Return an integer denoting the first missing positive integer.



Example Input
Input 1:

[1, 2, 0]
Input 2:

[3, 4, -1, 1]
Input 3:

[-8, -7, -6]


Example Output
Output 1:

3
Output 2:

2
Output 3:

1


Example Explanation
Explanation 1:

A = [1, 2, 0]
First positive integer missing from the array is 3.
Explanation 2:

A = [3, 4, -1, 1]
First positive integer missing from the array is 2.
Explanation 3:

A = [-8, -7, -6]
First positive integer missing from the array is 1.
 */
public class FirstMissingInteger {
    public static void main(String[] args) {
        FirstMissingInteger missingInteger = new FirstMissingInteger();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 4, -1, 1));
       // System.out.println("Find the first missing positive integer="+missingInteger.firstMissingPositive(arr));
        int[] arr1 = {3, 4, -1, 1};
        System.out.println("Find the first missing positive integer="+missingInteger.firstMissingPositive(arr1));
    }

    private int firstMissingPositive(ArrayList<Integer> arr) {
        int ans =0;
        return ans;
    }

    public int firstMissingPositive(int[] A) {
        int len = A.length;
        int i = 0;
        while(i < len) {
            int correctIndex = A[i] - 1;
            if(A[i] < 1 || A[i] > len || A[i] == A[correctIndex])  {
                i++;
            } else {
                int temp = A[i];
                A[i] = A[correctIndex];
                A[correctIndex] = temp;
            }
        }
        for(i = 0; i < len; i++) {
            if((i + 1) != A[i]) {
                return (i + 1);
            }
        }
        return len + 1;
    }
}
