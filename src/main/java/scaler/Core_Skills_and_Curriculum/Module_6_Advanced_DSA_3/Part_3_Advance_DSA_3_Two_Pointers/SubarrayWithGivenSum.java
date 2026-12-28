package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_3_Advance_DSA_3_Two_Pointers;

import scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_5_Advance_DSA_3_Backtracking_2.SubsetSumEqual_K;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. Subarray with given sum
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an array of positive integers A and an integer B, find and return first continuous subarray which adds to B.






If the answer does not exist return an array with a single integer "-1".

First sub-array means the sub-array for which starting index in minimum.








Problem Constraints

1 <= length of the array <= 100000
1 <= A[i] <= 109
1 <= B <= 109



Input Format

The first argument given is the integer array A.

The second argument given is integer B.



Output Format

Return the first continuous sub-array which adds to B and if the answer does not exist return an array with a single integer "-1".



Example Input

Input 1:

 A = [1, 2, 3, 4, 5]
 B = 5
Input 2:

 A = [5, 10, 20, 100, 105]
 B = 110


Example Output

Output 1:





 [2, 3]
Output 2:

 [-1]






Example Explanation

Explanation 1:

 [2, 3] sums up to 5.
Explanation 2:

 No subarray sums up to required number.
 */
public class SubarrayWithGivenSum {
    public static void main(String[] args) {
        SubarrayWithGivenSum withGivenSum = new SubarrayWithGivenSum();
       // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 5, 3, 4, 2));
        int[] arr = {1, 5, 3, 4, 2};
        int B = 3;
        System.out.println("Return the first continuous sub-array which adds to B and if the answer does not exist return an array with a single integer -1");
        System.out.println(withGivenSum.fineFirstContinuousSubarrayEqualToGivenSum(arr,B));
    }
    private int[]  fineFirstContinuousSubarrayEqualToGivenSum(int[] arr, int B) {
        int i=0, j=-1, sum = 0;
        while(i<arr.length && j<arr.length-1) {
            if (sum == B) return   Arrays.copyOfRange(arr, i, j+1);
            if (sum>B)
                sum -=arr[i++];
            else
                sum+=arr[++j];
        }
        int[] ans = {-1};
        if (arr[j] == B) ans[0] = arr[j];
        return ans;

    }
    private ArrayList<Integer> findEqualToGivenSum(ArrayList<Integer> arr, int B) {
        ArrayList<Integer> ans = new ArrayList<>();

        int i=0;
        int j = arr.size()-1;
        while(i<j){
            if(arr.get(i) + arr.get(j) == B) {
                ans.add(arr.get(i));
                ans.add(arr.get(j));
                return ans;
            }
            else if(arr.get(i) + arr.get(j) < B){
                i++;
            }
            else {
                j--;
            }
        }
        ans.add(-1);
        return ans;
    }
}
