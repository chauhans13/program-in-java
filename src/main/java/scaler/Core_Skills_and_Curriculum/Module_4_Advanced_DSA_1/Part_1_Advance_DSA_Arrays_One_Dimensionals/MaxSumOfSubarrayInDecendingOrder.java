package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_1_Advance_DSA_Arrays_One_Dimensionals;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Find the maximum sum of contiguous non-empty subarray within an array A of length N.



Problem Constraints
1 <= N <= 1e6
-1000 <= A[i] <= 1000



Input Format
The first and the only argument contains an integer array, A.



Output Format
Return an integer representing the maximum possible sum of the contiguous subarray.



Example Input
Input 1:

 A = [1, 2, 3, 4, -10]
Input 2:

 A = [-2, 1, -3, 4, -1, 2, 1, -5, 4]


Example Output
Output 1:

 10
Output 2:

 6


Example Explanation
Explanation 1:

 The subarray [1, 2, 3, 4] has the maximum possible sum of 10.
Explanation 2:

 The subarray [4,-1,2,1] has the maximum possible sum of 6.
 */
public class MaxSumOfSubarrayInDecendingOrder {
    public static void main(String[] args) {
        MaxSumOfSubarrayInDecendingOrder maxSum = new MaxSumOfSubarrayInDecendingOrder();
        //output 10
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 2, 1));
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 3, 5,0,1  ));
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(10, 4, 9,1,3,5 ));
        //System.out.println("Find the maximum sum of contiguous non-empty subarray="+maxSum.maxSubArray(arr));
        int[] arr = {10, 4, 9,1,3,5};
       // int[] arr = {3, 3, 5,0,1  };
        System.out.println("Find the maximum sum of contiguous non-empty subarray="+maxSum.maxSumOfSubarray(arr));
    }
    public static int maxSumOfSubarray(int[] nums) {
        int maxSum = 0;
        int currentSum = 0;
        for (int i = 0; i < nums.length; i++) {
              if (i > 0 && nums[i] >= nums[i - 1]) {
                maxSum = Math.max(maxSum, currentSum);
                currentSum = 0;
            }
            currentSum += nums[i];
        }
        maxSum = Math.max(maxSum, currentSum);
        return maxSum;


    }
    private int maxSubArray(final ArrayList<Integer> arr) {
        int sum =0;
        int ans =Integer.MIN_VALUE;
        int carray = 0;
        for(int i=0;i<arr.size();i++){
            if(i< arr.size()-1 && arr.get(i) > arr.get(i+1)) {
                sum = carray + arr.get(i);
                carray = sum < 0 ? 0 : sum;
                ans = Math.max(ans, sum);
            } else if(i == arr.size()-1 && arr.get(i-1) > arr.get(i)) {
                ans +=arr.get(i);
            }else {
                ans =0;
                sum =0;
                carray =0;
            }
        }
        return ans;
    }
}
