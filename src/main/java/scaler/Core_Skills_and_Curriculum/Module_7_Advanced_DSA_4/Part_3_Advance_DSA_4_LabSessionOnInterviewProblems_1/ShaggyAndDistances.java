package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_3_Advance_DSA_4_LabSessionOnInterviewProblems_1;

import javax.print.DocFlavor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/*
Q1. Shaggy and distances
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Shaggy has an array A consisting of N elements. We call a pair of distinct indices in that array a special if elements at those indices in the array are equal.


Shaggy wants you to find a special pair such that the distance between that pair is minimum. Distance between two indices is defined as |i-j|. If there is no special pair in the array, then return -1.



Problem Constraints

1 <= |A| <= 105



Input Format

The first and only argument is an integer array A.



Output Format

Return one integer corresponding to the minimum possible distance between a special pair.



Example Input

Input 1:

A = [7, 1, 3, 4, 1, 7]
Input 2:

A = [1, 1]


Example Output

Output 1:

 3
Output 2:

 1


Example Explanation

Explanation 1:

Here we have 2 options:
1. A[1] and A[4] are both 1 so (1,4) is a special pair and |1-4|=3.
2. A[0] and A[5] are both 7 so (0,5) is a special pair and |0-5|=5.
Therefore the minimum possible distance is 3.
Explanation 2:

Only possibility is choosing A[1] and A[2]
 */
public class ShaggyAndDistances {
    public static void main(String[] args) {
        ShaggyAndDistances shaggyAndDistances = new ShaggyAndDistances();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(7, 1, 3, 4, 1, 7));
        System.out.println("Return one integer corresponding to the minimum possible distance between a special pair.");
        System.out.println(shaggyAndDistances.findSpecialPairDistanceMinimum(arr));

    }

    private int findSpecialPairDistanceMinimum(ArrayList<Integer> arr) {
        int ans = Integer.MAX_VALUE;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.size();i++){
            if(map.containsKey(arr.get(i))){
                ans = Math.min(ans, i-map.get(arr.get(i)));
            }
            map.put(arr.get(i),i);
        }

        return ans==Integer.MAX_VALUE?-1:ans;
    }
}
