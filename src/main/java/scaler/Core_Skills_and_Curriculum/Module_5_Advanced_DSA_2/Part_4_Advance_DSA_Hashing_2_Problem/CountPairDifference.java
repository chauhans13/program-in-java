package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_4_Advance_DSA_Hashing_2_Problem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/*
Q2. Count Pair Difference
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given an array A of N integers and an integer B.
Count the number of pairs (i,j) such that A[i] - A[j] = B and i ≠ j.

Since the answer can be very large, return the remainder after dividing the count with 109+7.


Problem Constraints

1 <= N <= 105
1 <= A[i] <= 109
1 <= B <= 109


Input Format

First argument A is an array of integers and second argument B is an integer.


Output Format

Return an integer.


Example Input

Input 1:

A = [3, 5, 1, 2]
B = 4
Input 2:

A = [1, 2, 1, 2]
B = 1


Example Output

Output 1:

1
Output 2:

4


Example Explanation

Example 1:

The only pair is (2, 3) which gives difference as 4
Example 2:

The pair which gives difference as 3 are (2, 1), (4, 1), (2, 3) and (4, 3).
 */
public class CountPairDifference {
    public static void main(String[] args) {
        CountPairDifference pairDifference = new CountPairDifference();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 5, 1, 2));
        int K = 4;
        System.out.println("Count the pair of Difference in Array=");
        System.out.println(pairDifference.countPairOfDifference(arr,K));
    }

    private int countPairOfDifference(ArrayList<Integer> A, int B) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int count = 0;
        for(int i=0;i<A.size();i++){
            int val1 = A.get(i) - B;
            int val2 = A.get(i) + B;
            if(map.containsKey(val1))
                count += map.get(val1);
            if(map.containsKey(val2))
                count += map.get(val2);
            if(map.containsKey(A.get(i)))
                map.put(A.get(i),map.get(A.get(i))+1);
            else
                map.put(A.get(i), 1);

        }

        return count%1000000007;
    }
}
