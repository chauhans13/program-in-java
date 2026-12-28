package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_10_Advance_DSA_3_Hashing_3_Internal_Implementation_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
Q1. Longest Subarray Zero Sum
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an array A of N integers.
Find the length of the longest subarray in the array which sums to zero.

If there is no subarray which sums to zero then return 0.



Problem Constraints

1 <= N <= 105
-109 <= A[i] <= 109


Input Format

Single argument which is an integer array A.


Output Format

Return an integer.


Example Input

Input 1:

 A = [1, -2, 1, 2]
Input 2:

 A = [3, 2, -1]


Example Output

Output 1:

3
Output 2:

0


Example Explanation

Explanation 1:

 [1, -2, 1] is the largest subarray which sums up to 0.
Explanation 2:

 No subarray sums up to 0.
 */
public class LongestSubarrayZeroSum {
    public static void main(String[] args) {
        LongestSubarrayZeroSum zeroSum = new LongestSubarrayZeroSum();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, -2, 1, 2));
        System.out.println("Return an integer.\n");
        System.out.println(zeroSum.calculateLongestArraySumZero(arr));
    }


    private int calculateLongestArraySumZero(ArrayList<Integer> arr) {
        Map<Long,Integer> map = new HashMap();
        int ans = 0;
        long sum = 0l;
        // 1,-2,1,2
        for(int i=0;i<arr.size();i++){
           sum +=arr.get(i);
           if(sum == 0)
               ans = i + 1;// Subarray starts from the beginning
           if(map.containsKey(sum)){
               // Calculate the length of the subarray
               ans = Math.max(ans,i-map.get(sum));
           }else{
               map.put(sum,i);
           }

        }
        return ans;
    }
}
