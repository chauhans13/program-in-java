package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_4_Advance_DSA_Hashing_2_Problem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.stream.Collectors;

/*
Q1. Check Pair Sum
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an Array of integers B, and a target sum A.
Check if there exists a pair (i,j) such that Bi + Bj = A and i!=j.


Problem Constraints

1 <= Length of array B <= 105
0 <= Bi <= 109
0 <= A <= 109


Input Format

First argument A is the Target sum, and second argument is the array B


Output Format

Return an integer value 1 if there exists such pair, else return 0.


Example Input

Input 1:








A = 8
B = [3, 5, 1, 2, 1, 2]
Input 2:

A = 21
B = [9, 10, 7, 10, 9, 1, 5, 1, 5]









Example Output

Output 1:








1
Output 2:

0


Example Explanation

Example 1:
It is possible to obtain sum 8 using 3 and 5.
Example 2:
There is no such pair exists.

 */
public class CheckPairSum {
    public static void main(String[] args) {
        CheckPairSum pairSum = new CheckPairSum();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 5, 1, 2, 1, 2));
        int k = 8;
        System.out.println("Return an integer value 1 if there exists such pair, else return 0.=");
        System.out.println(pairSum.checkPairSum(k,arr));
    }

    private int checkPairSum(int B, ArrayList<Integer> A) {
        //HashSet<Integer> hs = (HashSet<Integer>) A.stream().collect(Collectors.toSet());
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<A.size();i++){
            int diff = B - A.get(i);
            if(hs.contains(diff))
                return 1;
            hs.add(A.get(i));
        }
        return 0;
    }
}
