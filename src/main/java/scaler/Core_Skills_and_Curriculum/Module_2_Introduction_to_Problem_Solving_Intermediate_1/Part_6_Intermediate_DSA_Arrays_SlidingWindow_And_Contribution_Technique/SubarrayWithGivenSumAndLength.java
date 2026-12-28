package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_6_Intermediate_DSA_Arrays_SlidingWindow_And_Contribution_Technique;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Given an array A of length N. Also given are integers B and C.

Return 1 if there exists a subarray with length B having sum C and 0 otherwise



Problem Constraints
1 <= N <= 105

1 <= A[i] <= 104

1 <= B <= N

1 <= C <= 109



Input Format
First argument A is an array of integers.

The remaining arguments B and C are integers



Output Format
Return 1 if such a subarray exist and 0 otherwise


Example Input
Input 1:
A = [4, 3, 2, 6, 1]
B = 3
C = 11
Input 2:

A = [4, 2, 2, 5, 1]
B = 4
C = 6


Example Output
Output 1:
1
Output 2:

0


Example Explanation
Explanation 1:
The subarray [3, 2, 6] is of length 3 and sum 11.
Explanation 2:
There are no such subarray.
 */
public class SubarrayWithGivenSumAndLength {
    public static void main(String[] args) {
        SubarrayWithGivenSumAndLength maxSum = new SubarrayWithGivenSumAndLength();
       /* ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(4, 3, 2, 6, 1));
        int sizeOfSubArray = 3;
        int sumOftheSizeOfSubArray = 11;*/
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(4, 2, 2, 5, 1));
       // int sizeOfSubArray = 4;
       // int sumOftheSizeOfSubArray = 6;
      /*  ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(6,4,9,5,6,1,9));
        int sizeOfSubArray = 7;
        int sumOftheSizeOfSubArray = 9;*/
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(6));
        int sizeOfSubArray = 1;
        int sumOftheSizeOfSubArray = 6;*/
        //System.out.println("sumOfSubarrayWithKtheLength="+maxSum.sumOfSubarrayWithKtheLengthUsingSlidingWindow(arr,sizeOfSubArray,sumOftheSizeOfSubArray));
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(30,25,40,35,20,45,50,55,22,18,15));
        int sizeOfSubArray = 3;
        int sumOftheSizeOfSubArray = 30;
        System.out.println("="+maxSum.sumOfSubarrayWithKtheLengthUsingSlidingWindow_1(arr,sizeOfSubArray,sumOftheSizeOfSubArray));
    }

    private int sumOfSubarrayWithKtheLengthUsingSlidingWindow(ArrayList<Integer> arr, int sizeOfSubArray,int sumOftheSizeOfSubArray) {
        int total = 0;
        for(int i=0;i<=sizeOfSubArray-1;i++){
            total +=arr.get(i);
        }
        int maxTotal = total;
        for(int i=sizeOfSubArray;i<arr.size();i++){
            if(maxTotal == sumOftheSizeOfSubArray)
                return 1;
            total = total - arr.get(i-sizeOfSubArray) + arr.get(i);
            maxTotal = total;
        }
        if(maxTotal == sumOftheSizeOfSubArray)
            return 1;
      return 0;

    }

    private int sumOfSubarrayWithKtheLengthUsingSlidingWindow_1(ArrayList<Integer> A, int B, int C) {
        int total=0;
        for(int i = 0;i<=B-1;i++){
            total +=A.get(i);
        }
        if(total/B < C)
            return 1;
        for(int i=B;i<A.size();i++){
            total = (total - A.get(i-B))+ A.get(i);
            if(total/B < C){
                return 1;
            }
        }
        return 0;
    }



}
