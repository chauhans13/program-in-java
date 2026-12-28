package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_4_Advance_DSA_3_Backtracking_1;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Permutations
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an integer array A of size N denoting collection of numbers , return all possible permutations.

NOTE:

No two entries in the permutation sequence should be the same.
For the purpose of this problem, assume that all the numbers in the collection are unique.
Return the answer in any order
WARNING: DO NOT USE LIBRARY FUNCTION FOR GENERATING PERMUTATIONS.
Example : next_permutations in C++ / itertools.permutations in python.
If you do, we will disqualify your submission retroactively and give you penalty points.


Problem Constraints

1 <= N <= 9



Input Format

Only argument is an integer array A of size N.



Output Format

Return a 2-D array denoting all possible permutation of the array.



Example Input

A = [1, 2, 3]


Example Output

[ [1, 2, 3]
  [1, 3, 2]
  [2, 1, 3]
  [2, 3, 1]
  [3, 1, 2]
  [3, 2, 1] ]

 */
public class Permutations {
    public static void main(String[] args) {
        Permutations permutations = new Permutations();
        ArrayList<Integer> input = new ArrayList(Arrays.asList(1, 2, 3));
        System.out.println("Return a 2-D array denoting all possible permutation of the array");
        permutations.permute(input);
    }

    private ArrayList<ArrayList<Integer>> permute(ArrayList<Integer> input) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> current = new ArrayList<>();
        int n = input.size();;
        boolean[] visit =  new boolean[n];
        for(int i=0;i<n;i++)
            visit[i] = false;
        generatePermutes(input,n,0,ans,visit,current);
        return ans;
    }

    private void generatePermutes(ArrayList<Integer> input, int n, int idx,ArrayList<ArrayList<Integer>> ans, boolean[] visit, ArrayList<Integer> current) {
        if(idx == n){
            ans.add(new ArrayList(current));
            return;
        }
        for(int i=0;i<n;i++){
            if(visit[i] ==false){
                visit[i] = true;
                current.add(idx,input.get(i));
                generatePermutes(input,n,idx+1,ans,visit,current);
                current.remove(current.size()-1);
                visit[i] = false;
            }
        }
    }

}
