package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_3_Advance_DSA_4_LabSessionOnHeapsAndGreedy;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Distribute Candy
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

N children are standing in a line. Each child is assigned a rating value.




You are giving candies to these children subjected to the following requirements:


Each child must have at least one candy.
Children with a higher rating get more candies than their neighbors.

What is the minimum number of candies you must give?






Problem Constraints

1 <= N <= 105
-109 <= A[i] <= 109



Input Format

The first and only argument is an integer array A representing the rating of children.



Output Format

Return an integer representing the minimum candies to be given.



Example Input

Input 1:

 A = [1, 2]
Input 2:

 A = [1, 5, 2, 1]


Example Output

Output 1:

 3
Output 2:

 7


Example Explanation

Explanation 1:

 The candidate with 1 rating gets 1 candy and candidate with rating 2 cannot get 1 candy as 1 is its neighbor.
 So rating 2 candidate gets 2 candies. In total, 2 + 1 = 3 candies need to be given out.
Explanation 2:

 Candies given = [1, 3, 2, 1]
 */
public class DistributeCandy {
    public static void main(String[] args) {
        DistributeCandy distributeCandy = new DistributeCandy();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 5, 2, 1));
        System.out.println();
        System.out.println(distributeCandy.candy(arr));
     }

    private int candy(ArrayList<Integer> arr) {
        int ans =0;
        int[] can = new int[arr.size()];
        Arrays.fill(can,1);
        // letf to right pass
        for(int i=1;i<arr.size();i++){
            if(arr.get(i)>arr.get(i-1)){
                can[i] = can[i-1]+1;
            }
        }
        // right to left pass
        for(int i = arr.size()-2; i>= 0; i--){
            if(arr.get(i) > arr.get(i+1)){
                if(can[i] > can[i+1]) continue;
                else
                    can[i] = can[i+1]+1;
            }
        }
        for(Integer i:can){
            ans +=i;
        }
        return ans;
    }
}
