package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_3_Intermediate_DSA_Introduction_to_Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Problem Description
Given an array A of N integers and also given two integers B and C. Reverse the elements of the array A within the given inclusive range [B, C].


Problem Constraints
1 <= N <= 105
1 <= A[i] <= 109
0 <= B <= C <= N - 1


Input Format
The first argument A is an array of integer.
The second and third arguments are integers B and C


Output Format
Return the array A after reversing in the given range.


Example Input
Input 1:

A = [1, 2, 3, 4]
B = 2
C = 3
Input 2:

A = [2, 5, 6]
B = 0
C = 2


Example Output
Output 1:

[1, 2, 4, 3]
Output 2:

[6, 5, 2]


Example Explanation
Explanation 1:

We reverse the subarray [3, 4].
Explanation 2:

We reverse the entire array [2, 5, 6].
 */
public class ReverseInRange {

    public static void main(String[] args) {
        List<Integer> A = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        int L = 2;
        int R = 3;
        System.out.println(new ReverseInRange().reversInRange((ArrayList<Integer>) A,L, R));
    }

    public ArrayList<Integer> reversInRange(ArrayList<Integer> A, int L, int R) {
        int temp;
        while(L< R){
            temp = A.get(L);
            A.set(L,A.get(R));
            A.set(R,temp);
            L++;
            R--;
        }
        return A;
    }
}
