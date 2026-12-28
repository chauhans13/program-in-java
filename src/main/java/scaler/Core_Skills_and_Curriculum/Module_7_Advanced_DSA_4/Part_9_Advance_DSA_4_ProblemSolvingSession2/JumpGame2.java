package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_9_Advance_DSA_4_ProblemSolvingSession2;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q4. Jump Game 2
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given an array of non-negative integers A, where each element in the array represents the maximum number of steps you can jump forward from that position.

A jump means moving from the current index to another index further in the array within the allowed range of steps defined by the value at the current index. For instance, if A[i] = 3, you can jump to any of the next 3 positions from index i (i.e., i+1, i+2, or i+3), provided these positions are within the bounds of the array.

Your task is to determine the minimum number of jumps required to reach the last index of the array, starting from the first index.

If it's not possible to reach the last index, return -1.


Problem Constraints

1 ≤ ∣A∣ ≤ 105
0 ≤ A[i] ≤105


Input Format

A single argument: an Integer array A of size N


Output Format

Return an integer representing the minimum number of jumps needed to reach the last index of the array.
If it's not possible to reach the last index, return -1.


Example Input

Input 1:
A = [2, 3, 1, 1, 4]
Input 2:
A = [0, 1, 1, 4]


Example Output

Output 1:
2
Output 2:
-1


Example Explanation

Explanation 1:
The first element A[0] = 2 means you can jump to index 1 or index 2.
From index 1 (A[1] = 3), you can jump to index 2, index 3, or index 4.
The optimal strategy is:
Jump from index 0 to index 1.
From index 1, jump directly to index 4 (the last index).
Therefore, the minimum number of jumps required is 2.
Explanation 2:
Since the first index has a value of 0, meaning you cannot move forward from there.
 */
public class JumpGame2 {
    public static void main(String[] args) {
        JumpGame2 jumpGame2 = new JumpGame2();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 3, 1, 1, 4));
        System.out.println("Return an integer representing the minimum number of jumps needed to reach the last index of the array.\n" +
                "If it's not possible to reach the last index, return -1.");
        System.out.println(jumpGame2.findMinimumJump(arr));
    }

    private int findMinimumJump(ArrayList<Integer> arr) {
        int jumps =0;
        int n = arr.size();
        if(arr.size() ==1) return 0;
        if(arr.get(0)==0) return -1;
        int curr = 0;
        int farthest = 0;
        for(int i=0;i<arr.size();i++) {
            farthest = Math.max(farthest, i + arr.get(i));
            if (farthest >= n - 1)
                return jumps + 1;
            if (i == curr) {
                jumps++;
                curr = farthest;
                if (curr <= i) return -1;
             }
            }
            return jumps;

        }
    private int findMinimumJump_1(ArrayList<Integer> arr) {
        int jumps =0;
        int n = arr.size();
        if(arr.size() ==1) return 0;
        if(arr.get(0)==0) return -1;
        int l = 0;
        int r = 0;
        while(r<n-1){
            int farthest  = 0;
            for(int i=l;i<=r;l++){
                farthest = Integer.max(farthest,i+arr.get(i));
            }
            if(farthest<=r)
                return -1;
            l = r +1;
            r = farthest;
            jumps ++;
        }
        return jumps;

    }
}
