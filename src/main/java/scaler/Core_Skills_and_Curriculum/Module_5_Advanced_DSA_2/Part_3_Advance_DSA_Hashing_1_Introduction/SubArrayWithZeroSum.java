package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_5_Advance_DSA_Hashing_1_Introduction;

import java.util.*;

/*
Sub-array with 0 sum
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given an array of integers A, find and return whether the given array contains a non-empty subarray with a sum equal to 0.

If the given array contains a sub-array with sum zero return 1, else return 0.



Problem Constraints
1 <= |A| <= 100000

-10^9 <= A[i] <= 10^9



Input Format
The only argument given is the integer array A.



Output Format
Return whether the given array contains a subarray with a sum equal to 0.



Example Input
Input 1:

 A = [1, 2, 3, 4, 5]
Input 2:

 A = [4, -1, 1]


Example Output
Output 1:

 0
Output 2:

 1


Example Explanation
Explanation 1:

 No subarray has sum 0.
Explanation 2:

 The subarray [-1, 1] has sum 0.
 */
public class SubArrayWithZeroSum {
    public static void main(String[] args) {
        SubArrayWithZeroSum query = new SubArrayWithZeroSum();
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
          ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(4, -1, 1));

        System.out.println("Return distinct element="+query.findSubArrayZeroSum(arr));
    }

    private int findSubArrayZeroSum(ArrayList<Integer> arr) {
        Set<Long> set = new HashSet<>();
        Long preSum =0l;
        for(Integer n:arr){
            preSum +=Long.valueOf(n);
            if(preSum == 0)
                return 1;
            else if (set.contains(preSum))
                return 1;
            set.add(preSum);
        }

        return 0;
    }
}
