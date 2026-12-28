package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_4_Intermediate_DSA_Arrays_PrefixSum;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Given an array A of N integers. Construct prefix sum of the array in the given array itself.


Problem Constraints
1 <= N <= 105
1 <= A[i] <= 103


Input Format
Only argument A is an array of integers.


Output Format
Return an array of integers denoting the prefix sum of the given array.


Example Input
Input 1:

A = [1, 2, 3, 4, 5]
Input 2:

A = [4, 3, 2]


Example Output
Output 1:

[1, 3, 6, 10, 15]
Output 2:

[4, 7, 9]


Example Explanation
Explanation 1:

The prefix sum array of [1, 2, 3, 4, 5] is [1, 3, 6, 10, 15].
Explanation 2:

The prefix sum array of [4, 3, 2] is [4, 7, 9].
 */
public class PrefixSum {
    public static void main(String[] args) {
        PrefixSum prefixSum = new PrefixSum();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

        //System.out.println("calculatePrefixSumInSameArray="+prefixSum.calculatePrefixSum(arr));
        System.out.println("calculatePrefixSumInSameArray="+prefixSum.calculatePrefixSumInSameArray(arr));
    }
    public ArrayList<Long> calculatePrefixSum(ArrayList<Integer> A){
        ArrayList<Long> prefix = new ArrayList<>();
        prefix.add(Long.valueOf(A.get(0)));
        for(int i=1;i<=A.size()-1;i++){
            prefix.add(prefix.get(i-1) + A.get(i));
        }
        return prefix;
    }
    public ArrayList<Integer> calculatePrefixSumInSameArray(ArrayList<Integer> A){
        // A.add(Long.valueOf(A.get(0)));
        for(int i=1;i<=A.size()-1;i++){
            A.set(i,A.get(i-1) + A.get(i));
        }
        return A;
    }
}
