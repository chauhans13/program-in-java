package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_8_Advance_DSA_Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/*
Q3. Subset
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given a set of distinct integers A, return all possible subsets.

NOTE:

Elements in a subset must be in non-descending order.
The solution set must not contain duplicate subsets.
Also, the subsets should be sorted in ascending ( lexicographic ) order.
The initial list is not necessarily sorted.


Problem Constraints
1 <= |A| <= 16
INTMIN <= A[i] <= INTMAX


Input Format
First and only argument of input contains a single integer array A.



Output Format
Return a vector of vectors denoting the answer.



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


Example Explanation
Explanation 1:

 You can see that these are all possible subsets.
Explanation 2:

You can see that these are all possible subsets.
 */
public class Subset {
    public static void main(String[] args) {
        Subset subset = new Subset();
        ArrayList<Integer> a = new ArrayList<>(Arrays.asList(1,2,3));
        System.out.println("Return a vector of vectors denoting the answer.="+subset.subsets(a));
    }

        ArrayList<ArrayList<Integer>> res;

    public ArrayList<ArrayList<Integer>> subsets(ArrayList<Integer> A) {
        Collections.sort(A);
        res = new ArrayList<>();
        res.add(new ArrayList<>());
        dfs(A, 0, new ArrayList<>());
        return res;
    }

    private void dfs(ArrayList<Integer> A, int idx, ArrayList<Integer> list) {
        if (idx == A.size()) {
            return;
        }

        list.add(A.get(idx));
        res.add(new ArrayList<>(list));

        dfs(A, idx + 1, list);
        list.remove(list.size() - 1);
        dfs(A, idx + 1, list);
    }
}
