package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_5_Advance_DSA_3_Backtracking_2;

import java.util.ArrayList;

/*
Q1. Print paths in Staircase
Solved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are climbing a staircase and it takes A steps to reach the top.

Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?

You need to return all the distinct ways to climb to the top in lexicographical order.



Problem Constraints

2 <= A <= 25



Input Format

The first and the only argument contains an integer A, the number of steps.



Output Format

Return an 2-D Integer Array, which denotes all the unique valid paths to reach the top.



Example Input

Input 1:

 A = 2
Input 2:

 A = 3



Example Output

Output 1:

[ [1, 1], [2] ]
Output 2:

[ [1, 1, 1], [1, 2], [2, 1] ]



Example Explanation

Explanation 1:

 Distinct ways to reach top: 1 + 1, 2.
Explanation 2:

 Distinct ways to reach top: 1 + 1 + 1, 1 + 2, 2 + 1.
 */
public class PrintPathsInStaircase {
    public static void main(String[] args) {
        PrintPathsInStaircase printPathsInStaircase = new PrintPathsInStaircase();
        int A = 4;
        System.out.println("");
        printPathsInStaircase.waysToClimb(A);
    }

    public ArrayList<ArrayList<Integer>> waysToClimb(int A) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> curr = new ArrayList<>();
        findPath(A,curr,ans);
        return ans;
    }
    public void findPath(int A,ArrayList<Integer> curr,ArrayList<ArrayList<Integer>> ans){
        if(A< 0){
            //ans.add(new ArrayList<>(curr));
            return;
        }
        if( A == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(1);
        findPath(A-1,curr,ans);
        curr.remove(curr.size()-1);

        curr.add(2);
        findPath(A-2,curr,ans);
        curr.remove(curr.size()-1);
    }
}
