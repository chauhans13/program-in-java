package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_1_Advance_DSA_Arrays_One_Dimensionals;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Given a vector A of non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it is able to trap after raining.



Problem Constraints
1 <= |A| <= 100000



Input Format
First and only argument is the vector A



Output Format
Return one integer, the answer to the question



Example Input
Input 1:

A = [0, 1, 0, 2]
Input 2:

A = [1, 2]


Example Output
Output 1:

1
Output 2:

0


Example Explanation
Explanation 1:

1 unit is trapped on top of the 3rd element.
Explanation 2:

No water is trapped.
 */
public class RainWaterTrapped {
    public static void main(String[] args) {
        RainWaterTrapped trapped = new RainWaterTrapped();
        //output 1
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0, 1, 0, 2));
        System.out.println(""+trapped.trap(arr));
    }

    private int trap(ArrayList<Integer> arr) {
        int[] leftMaxArr = new int[arr.size()];
        int[] rightMaxArr = new int[arr.size()];
        int ans =0;
        leftMaxArr[0] = arr.get(0);
        for(int i=1;i<arr.size();i++){
            leftMaxArr[i] = Math.max(leftMaxArr[i-1],arr.get(i));
        }
        rightMaxArr[arr.size()-1] = arr.get(arr.size()-1);
        for(int i=arr.size()-2;i>=0;i--){
            rightMaxArr[i] = Math.max(rightMaxArr[i+1],arr.get(i));
        }
        for(int i =1;i<arr.size()-1;i++){
            int support = Math.min(leftMaxArr[i-1],rightMaxArr[i+1]);
            if(support>arr.get(i)){
                ans += (support-arr.get(i));
            }

        }
        return ans;
    }
}

