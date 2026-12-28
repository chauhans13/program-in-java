package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_4_Advance_DSA_3_Backtracking_1;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q3. Generate Subsets
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a set of distinct integers A, return all possible subsets that can be formed from the elements of array A.



Problem Constraints

1 ≤ |A| ≤ 16

INT_MIN ≤ A[i] ≤ INT_MAX

Array A is given in increasing order.

All elements of array A are distinct.



Input Format

First and only argument of input contains a single integer array A.



Output Format

Return a vector of vectors denoting the answer in any order.



Example Input

Input 1:

A = [1]
Input 2:

A = [1, 2, 3]


Example Output

Output 1:

[
    []
    [1]
]
Output 2:

[
 []
 [1]
 [1, 2]
 [1, 2, 3]
 [1, 3]
 [2]
 [2, 3]
 [3]
]
 */
public class GenerateSubsets {
    public static void main(String[] args) {
        GenerateSubsets generateSubsets = new GenerateSubsets();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,3));
        System.out.println("Return a vector of vectors denoting the answer in any order.");
        System.out.println(generateSubsets.subsets(arr));
    }

    private ArrayList<ArrayList<Integer>> subsets(ArrayList<Integer> arr) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> curr = new ArrayList<>();
        generateSubsets(arr,0,curr,ans);
        return ans;
    }

    private void generateSubsets(ArrayList<Integer> arr, int idx, ArrayList<Integer> curr, ArrayList<ArrayList<Integer>> ans) {
        if(idx == arr.size()){
            ans.add(new ArrayList<>(curr));
            return;
        }
        generateSubsets(arr,idx+1,curr,ans); // does not select
        curr.add(arr.get(idx));
        generateSubsets(arr,idx+1,curr,ans);
        curr.remove(curr.size()-1);
    }
}
