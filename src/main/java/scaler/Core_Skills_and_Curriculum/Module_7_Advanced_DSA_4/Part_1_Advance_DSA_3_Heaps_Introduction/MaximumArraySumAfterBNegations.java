package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_1_Advance_DSA_3_Heaps_Introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/*
Q1. Maximum array sum after B negations
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an array of integers A and an integer B. You must modify the array exactly B number of times. In a single modification, we can replace any one array element A[i] by -A[i].


You need to perform these modifications in such a way that after exactly B modifications, sum of the array must be maximum.



NOTE: You can perform the modification on the same element multiple times.



Problem Constraints

1 <= length of the array <= 5*105
1 <= B <= 5 * 106
-100 <= A[i] <= 100



Input Format

The first argument given is an integer array A.
The second argument given is an integer B.



Output Format

Return an integer denoting the maximum array sum after B modifications.



Example Input

Input 1:

 A = [24, -68, -29, -9, 84]
 B = 4
Input 2:

 A = [57, 3, -14, -87, 42, 38, 31, -7, -28, -61]
 B = 10


Example Output

Output 1:

 196
Output 2:

 362


Example Explanation

Explanation 1:


Operation 1: Make -29 to 29,
Operation 2: Make -9 to 9,
Operation 3: Make 9 to -9,
Operation 4: Make -68 to 68.
Thus, the final array after 4 modifications = [24, 68, 29, -9, 84]
Explanation 2:

 Final array after B modifications = [57, -3, 14, 87, 42, 38, 31, 7, 28, 61]
 */
public class MaximumArraySumAfterBNegations {
    public static void main(String[] args) {
        MaximumArraySumAfterBNegations element = new MaximumArraySumAfterBNegations();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(24, -68, -29, -9, 84));
        int operation = 4;
        System.out.println("Return an integer denoting the maximum array sum after B modifications");
        System.out.println(element.maxiumSum(arr,operation));

    }
    public int maxiumSum(ArrayList<Integer> arr, int operation) {
        int sum =0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(arr);
        for(int i=0;i<operation;i++){
            int min = pq.remove();
            pq.add(min * -1);
        }
        for(int i= pq.size();i>0;i--){
            sum +=pq.remove();
        }
        return sum;
    }
}
