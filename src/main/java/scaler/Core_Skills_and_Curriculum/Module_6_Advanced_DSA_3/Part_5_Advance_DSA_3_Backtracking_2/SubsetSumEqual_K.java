package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_5_Advance_DSA_3_Backtracking_2;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q3. Subset Sum equal to K
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an integer array A of size N.


You are also given an integer B, you need to find whether their exist a subset in A whose sum equal B.

If there exist a subset then return 1 else return 0.

Note : Sum of elements of an empty subset is 0.




Problem Constraints

1 <= N <= 17

-109 <= A[i] <= 109

-109 <= B <= 109



Input Format

First argument is an integer array A.

Second argument is an integer B.



Output Format

Return 1 if there exist a subset with sum B else return 0.



Example Input

Input 1:

 A = [3, 34, -3, 12, 5, 2]
 B = 9
Input 2:

 A = [-8, 34, 4, 0, -5, -2]
 B = -20


Example Output

Output 1:

 1
Output 2:

 0


Example Explanation

Explanation 1:

 There is a subset (-3, 12) with sum 9.
Explanation 2:

 There is no subset that add up to -20.
 */
public class SubsetSumEqual_K {
    public static void main(String[] args) {
        SubsetSumEqual_K sumEqualK = new SubsetSumEqual_K();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 34, -3, 12, 5, 2));
        int K = 9;
        System.out.println("Return 1 if there exist a subset with sum B else return 0");
        System.out.println(sumEqualK.subsetSum(arr,K));

    }
    int ans = 0;
    private int subsetSum(ArrayList<Integer> arr, int K) {
        ArrayList<Integer> curr = new ArrayList<>();
        generateSubsets(arr,K,0,0);
        return ans;
    }

    private void generateSubsets(ArrayList<Integer> arr,int K, int idx,int sum) {
        if(idx == arr.size()){
            if(K == sum)
                ans=1;
            return;
        }
        generateSubsets(arr,K,idx+1,sum); // does not select
        //curr.add(arr.get(idx));
        sum+=arr.get(idx);
        generateSubsets(arr,K,idx+1,sum);
        //curr.remove(curr.size()-1);
        sum = 0;
    }
}
