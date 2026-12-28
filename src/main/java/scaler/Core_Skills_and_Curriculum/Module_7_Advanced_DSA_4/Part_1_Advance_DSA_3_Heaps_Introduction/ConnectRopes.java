package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_1_Advance_DSA_3_Heaps_Introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/*
Q1. Connect ropes
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given an array A of integers that represent the lengths of ropes.




You need to connect these ropes into one rope. The cost of joining two ropes equals the sum of their lengths.

Find and return the minimum cost to connect these ropes into one rope.






Problem Constraints

1 <= length of the array <= 100000
1 <= A[i] <= 1000



Input Format

The only argument given is the integer array A.



Output Format

Return an integer denoting the minimum cost to connect these ropes into one rope.



Example Input

Input 1:

 A = [1, 2, 3, 4, 5]
Input 2:

 A = [5, 17, 100, 11]


Example Output

Output 1:

 33
Output 2:

 182


Example Explanation

Explanation 1:

 Given array A = [1, 2, 3, 4, 5].
 Connect the ropes in the following manner:
 1 + 2 = 3
 3 + 3 = 6
 4 + 5 = 9
 6 + 9 = 15

 So, total cost  to connect the ropes into one is 3 + 6 + 9 + 15 = 33.
Explanation 2:

 Given array A = [5, 17, 100, 11].
 Connect the ropes in the following manner:
 5 + 11 = 16
 16 + 17 = 33
 33 + 100 = 133

 So, total cost  to connect the ropes into one is 16 + 33 + 133 = 182.
 */
public class ConnectRopes {
    public static void main(String[] args) {

        ConnectRopes ropes = new ConnectRopes();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 17, 100, 11));
        System.out.println("Return an integer denoting the minimum cost to connect these ropes into one rope.");
        System.out.println(ropes.miniumCostOfRope(arr));
    }

    private int miniumCostOfRope(ArrayList<Integer> arr) {
        int cost = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(arr);
        while(pq.size()>1){
            int fist = pq.remove();
            int second = pq.remove();
            cost += fist + second;
            pq.add(fist+second);
        }
        return cost;
    }
}
