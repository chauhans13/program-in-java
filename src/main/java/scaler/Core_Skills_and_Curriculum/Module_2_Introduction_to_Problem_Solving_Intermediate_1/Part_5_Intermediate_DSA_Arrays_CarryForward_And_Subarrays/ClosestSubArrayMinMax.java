package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_5_Intermediate_DSA_Arrays_CarryForward_And_Subarrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/**
 * Problem Description
 * Given an array A, find the size of the smallest subarray such that it contains at least one occurrence of the maximum value of the array
 *
 * and at least one occurrence of the minimum value of the array.
 *
 *
 *
 * Problem Constraints
 * 1 <= |A| <= 2000
 *
 *
 *
 * Input Format
 * First and only argument is vector A
 *
 *
 *
 * Output Format
 * Return the length of the smallest subarray which has at least one occurrence of minimum and maximum element of the array
 *
 *
 *
 * Example Input
 * Input 1:
 *
 * A = [1, 3, 2]
 * Input 2:
 *
 * A = [2, 6, 1, 6, 9]
 *
 *
 * Example Output
 * Output 1:
 *
 *  2
 * Output 2:
 *
 *  3
 *
 *
 * Example Explanation
 * Explanation 1:
 *
 *  Take the 1st and 2nd elements as they are the minimum and maximum elements respectievly.
 * Explanation 2:
 *
 *  Take the last 3 elements of the array.
 */
public class ClosestSubArrayMinMax {
    public static void main(String[] args) {
        ClosestSubArrayMinMax subArrray = new ClosestSubArrayMinMax();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 3, 2));
       // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 6, 1, 6, 9));
        System.out.println("Find Length of subArray="+subArrray.findLenghtOfSubArray_1(arr));
    }

      public int findLenghtOfSubArray(ArrayList<Integer> arr){
        int minLenght = Integer.MAX_VALUE;
        int minValue = Collections.min(arr);
        int maxValue = Collections.max(arr);
        int maxIdx = -1;
        int minIdx = -1;
        for(int i=arr.size()-1;i>=0;i--) {
            if (arr.get(i) == maxValue)
                maxIdx = i;
            if (arr.get(i) == minValue && maxIdx != -1) {
                int lenght = i - (maxIdx + 1);
                minLenght = Math.min(minLenght, lenght);
            }
        }
          for(int i=arr.size()-1;i>=0;i--) {
              if(arr.get(i) == minValue)
                minIdx = i;
           // if(arr.get(i) == maxValue && minIdx!=-1){
              if(arr.get(i) == maxValue && minIdx!=-1){
                int lenght = i - (minIdx +1);
                minLenght = Math.min(minLenght,lenght);
            }
        }
        return minLenght;
      }
    public int findLenghtOfSubArray_1(ArrayList<Integer> arr){
        int minLenght = Integer.MAX_VALUE;
        int minValue = Collections.min(arr);
        int maxValue = Collections.max(arr);
        int maxIdx = -1;
        int minIdx = -1;
        for(int i=arr.size()-1;i>=0;i--) {
            if (arr.get(i) == maxValue)
                maxIdx = i;
            if (arr.get(i) == minValue && maxIdx != -1) {
                int lenght = Math.abs(i - (maxIdx + 1));
                minLenght = Math.min(minLenght, lenght);
            }
            if (arr.get(i) == minValue)
                minIdx = i;
            // if(arr.get(i) == maxValue && minIdx!=-1){
            if (arr.get(i) == maxValue && minIdx != -1) {
                int lenght = Math.abs(i - (minIdx + 1));
                minLenght = Math.min(minLenght, lenght);
            }
        }
            return minLenght;
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        //to find the min and max find_min_max_value
        public void find_min_max_value(int[] A){
            for (int i = 0; i < A.length; i++) {
                if (A[i] > max) {
                    max = A[i];
                } else if (A[i] < min) {
                    min = A[i];
                }
            }
        }
    public int find_smallest_subarray(int[] A){
        //Global variable.

        int ans=A.length;
      // minimun index and maximum index.
        int imin = -1, imax = -1;
        for(int i=A.length -1; i >= 0; i--){
            if(A[i] == max){
                imax = i;
                if(imin!=-1){
                    ans = Math.min(ans, imin - imax + 1);
                }
            }
            if(A[i] == min){
                imin = i;
                if(imax!=-1){
                    ans = Math.min(ans, imax - imin + 1);
                }
            }
        }
        return ans;
    }

}
