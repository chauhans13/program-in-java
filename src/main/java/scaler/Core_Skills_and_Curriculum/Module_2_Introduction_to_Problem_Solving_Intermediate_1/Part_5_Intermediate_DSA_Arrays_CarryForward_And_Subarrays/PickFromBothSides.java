package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_5_Intermediate_DSA_Arrays_CarryForward_And_Subarrays;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
You are given an integer array A of size N.

You have to perform B operations. In one operation, you can remove either the leftmost or the rightmost element of the array A.

Find and return the maximum possible sum of the B elements that were removed after the B operations.

NOTE: Suppose B = 3, and array A contains 10 elements, then you can:

Remove 3 elements from front and 0 elements from the back, OR
Remove 2 elements from front and 1 element from the back, OR
Remove 1 element from front and 2 elements from the back, OR
Remove 0 elements from front and 3 elements from the back.


Problem Constraints
1 <= N <= 105

1 <= B <= N

-103 <= A[i] <= 103



Input Format
First argument is an integer array A.

Second argument is an integer B.



Output Format
Return an integer denoting the maximum possible sum of elements you removed.



Example Input
Input 1:

 A = [5, -2, 3 , 1, 2]
 B = 3
Input 2:

 A = [ 2, 3, -1, 4, 2, 1 ]
 B = 4


Example Output
Output 1:

 8
Output 2:

 9


Example Explanation
Explanation 1:

 Remove element 5 from front and element (1, 2) from back so we get 5 + 1 + 2 = 8
Explanation 2:

 Remove the first element and the last 3 elements. So we get 2 + 4 + 2 + 1 = 9
 */
public class PickFromBothSides {

    public static void main(String[] args) {
        PickFromBothSides side = new PickFromBothSides();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, -2, 3 , 1, 2));
        int operaton = 3;
        //Output
        // Remove element 5 from front and element (1, 2) from back so we get 5 + 1 + 2 = 8
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 3, -1, 4, 2, 1));
       // int operaton = 4;
        //output:  Remove the first element and the last 3 elements. So we get 2 + 4 + 2 + 1 = 9
       // System.out.println("Return the maximum possible sum of the B elements ="+side.FindMaximumPossibleSum(arr, operaton));
        System.out.println("Return the maximum possible sum of the B elements ="+side.solve(arr, operaton));
    }


    public int  FindMaximumPossibleSum(ArrayList<Integer> arr, int operation){
        int maxSum = 0;
        /*ArrayList<Integer> prefix = new ArrayList<>();
        prefix.add(arr.get(0));
        for(int i=1;i<arr.size();i++)
            prefix.add(prefix.get(i-1) + arr.get(i));*/
        int prefixSum =0;
        for(int i=0;i<arr.size();i++)
            prefixSum += arr.get(i);
        for(int i=0;i<operation;i++){
            int preSum = prefixSum - arr.get(i);
            int surSum = prefixSum - arr.get(arr.size()-1 - i);
            maxSum = Math.max(maxSum,preSum);
            maxSum = Math.max(maxSum,surSum);
        }
        return maxSum;
    }
    public int solve(ArrayList<Integer> A, int B) {
        int n = A.size();
        int b = B, b2= B,i=0,j=n-1,sum = 0;
        while(b>0){
            sum = sum + A.get(i++);
            b--;
        }
        int ans = sum;
        while(b2>0){
            sum = sum - A.get(--i);
            sum = sum + A.get(j--);
            ans =Math.max(ans,sum);
            b2--;
        }
        return ans;
    }

        public int solve(int[] A, int B) {
            int n = A.length;
            int []suff = new int[n + 1];
            suff[n] = 0;
            suff[n - 1] = A[n - 1];
            for(int i = n - 2; i >= 0; i--){
                suff[i] = A[i] + suff[i + 1];
            }
            int pref_sum = 0;
            int ans = suff[n - B];
            for(int i = 0; i < B; i++){
                pref_sum = pref_sum + A[i];
                int suff_sum = suff[n - B + (i + 1)];
                ans = Math.max(ans, pref_sum + suff_sum);
            }
            return ans;
        }

}
