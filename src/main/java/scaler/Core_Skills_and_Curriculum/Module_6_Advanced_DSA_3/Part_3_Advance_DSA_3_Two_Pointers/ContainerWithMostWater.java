package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_3_Advance_DSA_3_Two_Pointers;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Container With Most Water
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given N non-negative integers A[0], A[1], ..., A[N-1] , where each represents a point at coordinate (i, A[i]).

N vertical lines are drawn such that the two endpoints of line i is at (i, A[i]) and (i, 0).

Find two lines, which together with x-axis forms a container, such that the container contains the most water. You need to return this maximum area.

Note: You may not slant the container. It is guaranteed that the answer will fit in integer limits.








Problem Constraints

1 <= N <= 105

1 <= A[i] <= 105








Input Format

Single Argument representing a 1-D array A.



Output Format

Return single Integer denoting the maximum area you can obtain.



Example Input

Input 1:

A = [1, 5, 4, 3]
Input 2:

A = [1]


Example Output

Output 1:

 6
Output 2:

 0


Example Explanation

Explanation 1:

5 and 3 are distance 2 apart. So size of the base = 2. Height of container = min(5, 3) = 3.
So total area = 3 * 2 = 6


Explanation 2:

No container is formed.
 */
public class ContainerWithMostWater {
    public static void main(String[] args) {
        ContainerWithMostWater containerWithMostWater = new ContainerWithMostWater();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 5, 4, 3));
        System.out.println("Return single Integer denoting the maximum area you can obtain.");
        System.out.println(containerWithMostWater.maxArea(arr));
    }

    private int maxArea(ArrayList<Integer> arr) {
         int ans = 0;
         int i=0;
         int j = arr.size()-1;
         while(i<j){
                ans = Math.max(ans, (j - i) * Math.min(arr.get(i),arr.get(j)));
                if(arr.get(i)< arr.get(j)){
                    i++;
                }
                else {
                    j--;
                }
         }
        return ans;
    }
}
