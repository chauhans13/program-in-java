package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_6_Intermediate_DSA_Arrays_SlidingWindow_And_Contribution_Technique;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Problem Description
 * Given an array A of N non-negative numbers and a non-negative number B,
 * you need to find the number of subarrays in A with a sum less than B.
 * We may assume that there is no overflow.
 *
 *
 *
 * Problem Constraints
 * 1 <= N <= 5 x 103
 *
 * 1 <= A[i] <= 1000
 *
 * 1 <= B <= 107
 *
 *
 *
 * Input Format
 * First argument is an integer array A.
 *
 * Second argument is an integer B.
 *
 *
 *
 * Output Format
 * Return an integer denoting the number of subarrays in A having sum less than B.
 *
 *
 *
 * Example Input
 * Input 1:
 *
 *  A = [2, 5, 6]
 *  B = 10
 * Input 2:
 *
 *  A = [1, 11, 2, 3, 15]
 *  B = 10
 *
 *
 * Example Output
 * Output 1:
 *
 *  4
 * Output 2:
 *
 *  4
 *
 *
 * Example Explanation
 * Explanation 1:
 *
 *  The subarrays with sum less than B are {2}, {5}, {6} and {2, 5},
 * Explanation 2:
 *
 *  The subarrays with sum less than B are {1}, {2}, {3} and {2, 3}
 */
public class CountingSubarrays {

    public static void main(String[] args) {
        CountingSubarrays countingSubarrays = new CountingSubarrays();
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 5, 6));
        int number = 10;*/ // output 4
       /* ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 11, 2, 3, 15));
        int number = 10;*/ // output 4
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3,12,11,11,11,15));
        int number = 12; // output 4
        System.out.println("find the number of subarrays in A with a sum less than B Using Prefix="+countingSubarrays.findSubarraysSumLessThenGivenNumberUsingPrefix(arr,number));
        System.out.println("find the number of subarrays in A with a sum less than B Using CarrayForward="+countingSubarrays.findSubarraysSumLessThenGivenNumberUsingCarryForward(arr,number));
    }

    private int findSubarraysSumLessThenGivenNumberUsingPrefix(ArrayList<Integer> arr, int number) {
      int count =0;
      ArrayList<Integer> psum = new ArrayList<>();
      psum.add(arr.get(0));
      for(int i=1;i<arr.size();i++){
          psum.add(psum.get(i-1)+ arr.get(i));
      }
        int sum =0;
      for(int i=0;i<arr.size();i++){
          for(int j=i;j<arr.size();j++){
              if(i==0)
                  sum = psum.get(j);
              else {
                  sum =  psum.get(j) -  psum.get(i -1);
              }
              if(sum<number)
                  count ++;
          }
      }
      return count;
    }

    private int findSubarraysSumLessThenGivenNumberUsingCarryForward(ArrayList<Integer> arr, int number) {
        int count =0;
        for(int i=0;i<arr.size();i++){
            int sum =0;
            for(int j=i;j<arr.size();j++){
                sum +=arr.get(j);
                if(sum<number)
                    count ++;
            }
        }
        return count;
    }

    public int solveUsingBruteForce (int[] A, int B) {
        int n = A.length;
        int res = 0;
        for(int s = 0; s < n; s++){
            for(int e = s; e < n; e++){
                int sum = 0;
                for(int k = s; k <= e; k++){
                    sum = sum + A[k];
                }
                if(sum < B){
                    res++;
                }
            }
        }
        return res;
    }
}
