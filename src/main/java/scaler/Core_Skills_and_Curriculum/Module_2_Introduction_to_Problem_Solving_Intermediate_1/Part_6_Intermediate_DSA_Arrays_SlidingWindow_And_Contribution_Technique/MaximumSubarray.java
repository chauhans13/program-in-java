package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_6_Intermediate_DSA_Arrays_SlidingWindow_And_Contribution_Technique;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
You are given an integer array C of size A. Now you need to find a subarray (contiguous elements) so that the sum of contiguous elements is maximum.
But the sum must not exceed B.


Problem Constraints
1 <= A <= 103
1 <= B <= 109
1 <= C[i] <= 106


Input Format
The first argument is the integer A.
The second argument is the integer B.
The third argument is the integer array C.


Output Format
Return a single integer which denotes the maximum sum.


Example Input
Input 1:
A = 5
B = 12
C = [2, 1, 3, 4, 5]
Input 2:

A = 3
B = 1
C = [2, 2, 2]


Example Output
Output 1:
12
Output 2:

0


Example Explanation
Explanation 1:
We can select {3,4,5} which sums up to 12 which is the maximum possible sum.
Explanation 2:

All elements are greater than B, which means we cannot select any subarray.
Hence, the answer is 0.
 */
public class MaximumSubarray {

    public static void main(String[] args) {
        MaximumSubarray maxSum = new MaximumSubarray();
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 1, 3, 4, 5));
        int upperSum = 12;*/
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 2, 2));
        int upperSum = 1;*/
     /*   ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3,8,8,9,7));
        int upperSum = 7;*/
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,4,4,5,5,5,7,5));
        int upperSum = 14;
        System.out.println("maxSubarray="+maxSum.maxSubarray(arr.size(),upperSum,arr));
    }

    public int maxSubarray(int n, int B, ArrayList<Integer> arr) {
        int maxSub=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<arr.size();j++){
                sum += arr.get(j);
                if (sum > B) {
                    break;
                }
                maxSub = Math.max(maxSub,sum);
            }

        }

        return maxSub!=Integer.MIN_VALUE?maxSub:0;
    }

}
