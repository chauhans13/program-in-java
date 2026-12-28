package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_7_AdvanceDSA_Sorting_2_QuickSort_ComparatorProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/*
 Sort 01
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description
Given an array A of 0s and 1s of length N. Sort this array.

Note - Do not use any sorting algorithm or library's sort method.



Problem Constraints
1 ≤ N ≤ 105

0 ≤ A[i] ≤ 1



Input Format
First argument A is an array of length N.



Output Format
Return the sorted array.



Example Input
Input 1:

A = [0,0,1,0,1,1,0]
Input 2:

A = [1,0]


Example Output
Output 1:

[0,0,0,0,1,1,1]
Output 2:

[0,1]
 */
public class Sort_01 {
    public static void main(String[] args) {
        Sort_01 sort01 = new Sort_01();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0,0,1,0,1,1,0));
        System.out.println("Sort the element base upon 01 as="+sort01.sortElementBaseUpon01(arr));
    }

    private ArrayList<Integer> sortElementBaseUpon01(ArrayList<Integer> arr) {
        Collections.sort(arr,(a, b)->{
            return a.compareTo(b);
        });
        return arr;
    }
}
