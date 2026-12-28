package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_3_Intermediate_DSA_Introduction_to_Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/*
Problem Description
Given an array A of size N. You need to find the sum of Maximum and Minimum element in the given array.


Problem Constraints
1 <= N <= 105
-109 <= A[i] <= 109


Input Format
First argument A is an integer array.


Output Format
Return the sum of maximum and minimum element of the array


Example Input
Input 1:

A = [-2, 1, -4, 5, 3]
Input 2:

A = [1, 3, 4, 1]


Example Output
Output 1:

1
Output 2:

5


Example Explanation
Explanation 1:

Maximum Element is 5 and Minimum element is -4. (5 + (-4)) = 1.
Explanation 2:

Maximum Element is 4 and Minimum element is 1. (4 + 1) = 5.
 */
public class SumOfMaxMinArray {
    public static void main(String[] args) {
        List<Integer> A =  new ArrayList<>(Arrays.asList(-2, 1, -4, 5, 3));
        System.out.println(new SumOfMaxMinArray().sumOfMaxAndMinInArray((ArrayList<Integer>) A));
    }

    public int sumOfMaxAndMinInArray(ArrayList<Integer> A) {

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int a : A) {
            if (a > max) {
                max = a;
            }
            if (a < min) {
                min = a;
            }
        }
        return max + min;
    }
}
