package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_8_Advance_DSA_Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Q2. Permutations
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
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


Example Explanation
All the possible permutation of array [1, 2, 3].
 */
public class Permutations {
    public static void main(String[] args) {
        Permutations per = new Permutations();
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3));
        int[] a ={1,2,3};
        System.out.println("Return a 2-D array denoting all possible permutation of the array.="+per.permute(a));
    }

    private int[][]  permute(int[] A) {
        List<List<Integer>> result = new ArrayList();
        boolean[] visited = new boolean[A.length];
        List<Integer> permutation = new ArrayList();

        permuteRecursive(0, visited, result, permutation, A);

        int[][] resultInt =result.stream().map(l -> l.stream().mapToInt(Integer::intValue).toArray()).toArray(int[][]::new);
        return resultInt;
    }

    private void permuteRecursive(int index, boolean[] visited, List<List<Integer>> result, List<Integer> permutation, int[] A){
        if(index == A.length){
            result.add(new ArrayList(permutation));
            return;
        }

        for(int i = 0; i < A.length; i++){
            if(!visited[i]){
                visited[i] = true;
                permutation.add(A[i]);
                permuteRecursive(index+1, visited, result, permutation, A);
                permutation.remove(index);
                visited[i] = false;
            }
        }
    }


    public class Solution {
        int row=0;

        public int[][] permute(int[] A) {
            int[][] ans = new int[fact(A.length)][A.length];
            boolean[] used = new boolean[A.length];
            int[] perm = new int[A.length];
            permuatation(A,0,used,perm,ans);

            return ans;
        }

        public void permuatation(int[] A, int pos, boolean[] used, int[] perm,int[][] ans){
            if(pos==A.length){
                for(int i=0;i<perm.length;i++){
                    ans[row][i] = perm[i];
                }
                row++;
                return;
            }

            for(int i=0;i<A.length;i++){
                if(used[i]==false){
                    used[i] = true;
                    perm[pos] = A[i];

                    permuatation(A,pos+1,used,perm,ans);

                    used[i]=false;
                    perm[pos] = 0;
                }
            }

        }

        public  int fact(int n){
            int fact = 1;
            for(int i=n;i>0;i--){
                fact*=i;
            }
            return fact;
        }
    }
}
