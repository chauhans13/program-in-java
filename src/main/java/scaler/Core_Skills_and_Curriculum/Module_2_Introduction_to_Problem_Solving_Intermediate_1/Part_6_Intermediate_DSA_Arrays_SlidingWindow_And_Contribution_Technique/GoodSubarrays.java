package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_6_Intermediate_DSA_Arrays_SlidingWindow_And_Contribution_Technique;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Problem Description
 * Given an array of integers A, a subarray of an array is said to be good if it fulfills any one of the criteria:
 * 1. Length of the subarray is be even, and the sum of all the elements of the subarray must be less than B.
 * 2. Length of the subarray is be odd, and the sum of all the elements of the subarray must be greater than B.
 * Your task is to find the count of good subarrays in A.
 *
 *
 * Problem Constraints
 * 1 <= len(A) <= 5 x 103
 * 1 <= A[i] <= 103
 * 1 <= B <= 107
 *
 *
 * Input Format
 * The first argument given is the integer array A.
 * The second argument given is an integer B.
 *
 *
 * Output Format
 * Return the count of good subarrays in A.
 *
 *
 * Example Input
 * Input 1:
 * A = [1, 2, 3, 4, 5]
 * B = 4
 * Input 2:
 *
 * A = [13, 16, 16, 15, 9, 16, 2, 7, 6, 17, 3, 9]
 * B = 65
 *
 *
 * Example Output
 * Output 1:
 * 6
 * Output 2:
 *
 * 36
 *
 *
 * Example Explanation
 * Explanation 1:
 * Even length good subarrays = {1, 2}
 * Odd length good subarrays = {1, 2, 3}, {1, 2, 3, 4, 5}, {2, 3, 4}, {3, 4, 5}, {5}
 * Explanation 1:
 * There are 36 good subarrays
 */
public class GoodSubarrays {
    public static void main(String[] args) {
        GoodSubarrays goodSubarrays = new GoodSubarrays();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        int number = 4;
        System.out.println(goodSubarrays.findCountOfGoodArrayUsingPrefixSum(arr,number));
        System.out.println(goodSubarrays.findCountOfGoodArrayUsingCarryForward(arr,number));
    }

    private int findCountOfGoodArrayUsingPrefixSum(ArrayList<Integer> arr, int number) {
        ArrayList<Integer> psum = new ArrayList<>();
        psum.add(arr.get(0));
        for(int i=1;i<arr.size();i++){
            psum.add(psum.get(i-1)+arr.get(i));
        }
        int maxsum = 0;
        int sum = 0;
        for(int i=0;i<arr.size();i++){
            for(int j=i;j<arr.size();j++){
                if(i == 0){
                    sum = psum.get(j);
                }
                else{
                    sum =  psum.get(j) -  psum.get(i -1);
                }
                int len = j - i + 1;
                if((len % 2 == 0 & sum < number) || (len % 2 !=0 & sum > number)){
                    maxsum++;
                }
            }
        }
        return maxsum;
    }
    private int findCountOfGoodArrayUsingCarryForward(ArrayList<Integer> arr, int number) {
        int count = 0;
        for(int i=0;i<arr.size();i++){
            int sum=0;
            for(int j=i;j<arr.size();j++){
                int len = j - i + 1;
                sum +=arr.get(j);
                if((len % 2 == 0 & sum < number) || (len % 2 !=0 & sum > number)){
                    count++;
                }
            }
        }
        return count;
    }
    public int BruteForceApproachsolve(int[] A, int B) {
        int n = A.length;
        int res = 0;
        for(int s = 0; s < n; s++){
            for(int e = s; e < n; e++){
                int sum = 0;
                int len = 0;
                for(int k = s; k <= e; k++){
                    sum = sum + A[k];
                    len++;
                }
                if((len % 2 == 0 & sum < B) || (len % 2 !=0 & sum > B)){
                    res++;
                }
            }
        }
        return res;
    }
}
